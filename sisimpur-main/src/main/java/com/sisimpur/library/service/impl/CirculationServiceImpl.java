package com.sisimpur.library.service.impl;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.CirculationDTO;
import com.sisimpur.library.exception.BusinessException;
import com.sisimpur.library.exception.ResourceNotFoundException;
import com.sisimpur.library.model.Book;
import com.sisimpur.library.model.Circulation;
import com.sisimpur.library.model.User;
import com.sisimpur.library.repository.BookRepository;
import com.sisimpur.library.repository.CirculationRepository;
import com.sisimpur.library.repository.UserRepository;
import com.sisimpur.library.service.CirculationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CirculationServiceImpl implements CirculationService {

    private final CirculationRepository circulationRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public ApiResponse<List<CirculationDTO.CirculationResponse>> borrowBooks(CirculationDTO.BorrowBooksRequest request) {

        if (request.book_ids() == null || request.book_ids().isEmpty()) {
            throw new BusinessException("No book IDs provided for borrowing");
        }

        log.info("User {} borrowing books: {}", request.user_id(), request.book_ids());

        User user = findUserById(request.user_id());
        List<CirculationDTO.CirculationResponse> responses = new ArrayList<>();

        for (Long bookId : request.book_ids()) {
            Book book = findBookById(bookId);

            if (circulationRepository.findActiveCirculationByBookId(bookId).isPresent()) {
                throw new BusinessException("Book with id " + bookId + " is already borrowed");
            }

            Circulation circulation = Circulation.builder()
                    .user(user)
                    .book(book)
                    .borrowedDate(LocalDateTime.now())
                    .build();

            Circulation savedCirculation = circulationRepository.save(circulation);
            responses.add(toCirculationResponse(savedCirculation));

            log.info("Book {} borrowed successfully by user {}", bookId, request.user_id());

        }

        return ApiResponse.success("Books borrowed successfully", responses);
    }

    @Override
    public ApiResponse<List<CirculationDTO.CirculationResponse>> returnBooks(CirculationDTO.ReturnBooksRequest request) {

        if (request.book_ids() == null || request.book_ids().isEmpty()) {
            throw new BusinessException("No book IDs provided for returning");
        }

        log.info("User {} returning books: {}", request.user_id(), request.book_ids());

        User user = findUserById(request.user_id());
        List<CirculationDTO.CirculationResponse> responses = new ArrayList<>();

        for (Long bookId : request.book_ids()) {
            Book book = findBookById(bookId);

            Circulation circulation = circulationRepository
                    .findActiveCirculationByUserAndBook(request.user_id(), bookId)
                    .orElseThrow(() -> new BusinessException(
                            "No active borrow record found for user " + request.user_id() + " and book " + bookId
                    ));

            circulation.setReturnedDate(LocalDateTime.now());
            Circulation updatedCirculation = circulationRepository.save(circulation);
            responses.add(toCirculationResponse(updatedCirculation));

            log.info("Book {} returned successfully by user {}", bookId, request.user_id());

        }

        return ApiResponse.success("Books returned successfully", responses);

    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<List<CirculationDTO.CirculationResponse>> getActiveBorrowsByUser(Long userId) {
        log.info("Fetching active borrows for user: {}", userId);

        User user = findUserById(userId);
        List<Circulation> circulations = circulationRepository.findActiveBorrowsByUser(userId);

        List<CirculationDTO.CirculationResponse> responses = circulations.stream()
                .map(this::toCirculationResponse)
                .collect(Collectors.toList());

        if (responses.isEmpty()) {
            log.info("No active borrows found for user {}", userId);
            return ApiResponse.empty("No active borrows found for user with id: " + userId);
        }

        log.info("Found {} active borrows for user {}", responses.size(), userId);
        return ApiResponse.success("Active borrows retrieved successfully", responses);
    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<CirculationDTO.CirculationResponse> getCurrentBorrowerOfBook(Long bookId) {

        log.info("Fetching current borrower of book: {}", bookId);

        Book book = findBookById(bookId);
        Circulation circulation = circulationRepository
                .findActiveCirculationByBookId(bookId)
                .orElseThrow(() -> new BusinessException("Book with id " + bookId + " is not currently borrowed"));

        log.info("Book {} is currently borrowed by user {}", bookId, circulation.getUser().getId());
        return ApiResponse.success("Current borrower retrieved successfully", toCirculationResponse(circulation));

    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<List<CirculationDTO.CirculationResponse>> getOverdueBooks(Integer days) {

        log.info("Fetching overdue books with {} days threshold", days);
        int overdueThreshold = (days != null && days > 0) ? days : 14;

        LocalDateTime overdueDate = LocalDateTime.now().minusDays(overdueThreshold);
        List<Circulation> overdueCirculations = circulationRepository.findOverdueBooks(overdueDate);

        List<CirculationDTO.CirculationResponse> responses = overdueCirculations.stream()
                .map(this::toCirculationResponse)
                .collect(Collectors.toList());

        if (responses.isEmpty()) {
            log.info("No overdue books found (threshold: {} days)", overdueThreshold);
            return ApiResponse.empty("No overdue books found (threshold: " + overdueThreshold + " days)");
        }

        log.info("Found {} overdue books (borrowed more than {} days ago)", responses.size(), overdueThreshold);
        return ApiResponse.success("Overdue books retrieved successfully", responses);

    }

    private CirculationDTO.CirculationResponse toCirculationResponse(Circulation circulation) {
        return new CirculationDTO.CirculationResponse(
                circulation.getId(),
                circulation.getUser().getId(),
                circulation.getUser().getName(),
                circulation.getBook().getId(),
                circulation.getBook().getTitle(),
                circulation.getBorrowedDate().format(FORMATTER),
                circulation.getReturnedDate() != null ? circulation.getReturnedDate().format(FORMATTER) : null
        );
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    private Book findBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }
}