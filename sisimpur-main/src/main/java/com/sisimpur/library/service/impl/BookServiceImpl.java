package com.sisimpur.library.service.impl;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.BookDTO;
import com.sisimpur.library.exception.ResourceNotFoundException;
import com.sisimpur.library.mapper.BookMapper;
import com.sisimpur.library.model.Author;
import com.sisimpur.library.model.Book;
import com.sisimpur.library.repository.AuthorRepository;
import com.sisimpur.library.repository.BookRepository;
import com.sisimpur.library.repository.CirculationRepository;
import com.sisimpur.library.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CirculationRepository circulationRepository;
    private final BookMapper bookMapper;

    @Override
    public ApiResponse<BookDTO.BookResponse> createBook(BookDTO.CreateBookRequest request) {

        log.info("Creating book with title: {}", request.title());

        Author author = findAuthorById(request.author_id());

        Book book = bookMapper.toEntity(request);
        book.setAuthor(author);

        Book savedBook = bookRepository.save(book);

        log.info("Book created successfully with id: {}", savedBook.getId());
        return ApiResponse.success("Book created successfully", toBookResponse(savedBook));

    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<BookDTO.BookResponse> getBookById(Long id) {

        log.info("Fetching book with id: {}", id);
        Book book = findBookById(id);

        return ApiResponse.success("Book fetched successfully", toBookResponse(book));

    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<List<BookDTO.BookResponse>> getAllBooks() {

        log.info("Fetching all books");
        List<Book> books = bookRepository.findAll();

        if (books.isEmpty()) {
            log.info("No books found in the system");
            return ApiResponse.success("No books found", Collections.emptyList());
        }

        List<BookDTO.BookResponse> responses = books.stream()
                .map(this::toBookResponse)
                .collect(Collectors.toList());

        log.info("Found {} books in the system", responses.size());
        return ApiResponse.success("Books fetched successfully", responses);

    }

    @Override
    public ApiResponse<BookDTO.BookResponse> updateBook(Long id, BookDTO.UpdateBookRequest request) {

        log.info("Updating book with id: {}", id);
        Book book = findBookById(id);

        if (request.author_id() != null) {
            Author author = findAuthorById(request.author_id());
            book.setAuthor(author);
        }

        bookMapper.updateEntityFromRequest(request, book);
        Book updatedBook = bookRepository.save(book);

        log.info("Book updated successfully with id: {}", updatedBook.getId());
        return ApiResponse.success("Book updated successfully", toBookResponse(updatedBook));

    }

    @Override
    public void deleteBook(Long id) {

        log.info("Deleting book with id: {}", id);
        Book book = findBookById(id);

        bookRepository.delete(book);
        log.info("Book deleted successfully with id: {}", id);

    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<List<BookDTO.BookResponse>> searchBooks(String title, String authorName, String genre, Integer publishedYear, Boolean available) {

        log.info("Searching books with filters - title: {}, author: {}, genre: {}, year: {}, available: {}",
                title, authorName, genre, publishedYear, available);

        String searchTitle = (title != null && title.trim().isEmpty()) ? null : title;
        String searchAuthor = (authorName != null && authorName.trim().isEmpty()) ? null : authorName;
        String searchGenre = (genre != null && genre.trim().isEmpty()) ? null : genre;

        List<Book> books = bookRepository.searchBooks(searchTitle, searchAuthor, searchGenre, publishedYear);

        List<BookDTO.BookResponse> responses = books.stream()
                .map(this::toBookResponse)
                .collect(Collectors.toList());

        if (available != null) {
            responses = responses.stream()
                    .filter(book -> book.available() == available)
                    .collect(Collectors.toList());
        }

        if (responses.isEmpty()) {
            log.info("No books found matching the search criteria");
            throw new ResourceNotFoundException("No books found matching the search criteria");
        }

        log.info("Found {} books matching the search criteria", responses.size());
        return ApiResponse.success("Books fetched successfully", responses);

    }

    private BookDTO.BookResponse toBookResponse(Book book) {
        BookDTO.BookResponse response = bookMapper.toResponse(book);
        boolean isAvailable = circulationRepository.findActiveCirculationByBookId(book.getId()).isEmpty();
        return new BookDTO.BookResponse(
                response.id(),
                response.title(),
                response.authorId(),
                response.authorName(),
                response.genre(),
                response.publishedYear(),
                isAvailable
        );
    }

    private Book findBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    private Author findAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }
}
