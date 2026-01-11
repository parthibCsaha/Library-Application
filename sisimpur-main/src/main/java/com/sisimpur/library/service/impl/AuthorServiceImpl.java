package com.sisimpur.library.service.impl;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.AuthorDTO;
import com.sisimpur.library.exception.ResourceNotFoundException;
import com.sisimpur.library.mapper.AuthorMapper;
import com.sisimpur.library.model.Author;
import com.sisimpur.library.model.Book;
import com.sisimpur.library.repository.AuthorRepository;
import com.sisimpur.library.service.AuthorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    @Override
    public ApiResponse<AuthorDTO.AuthorResponse> createAuthor(AuthorDTO.CreateAuthorRequest request) {

        log.info("Creating author with name: {}", request.name());

        Author author = authorMapper.toEntity(request);

        if (request.books() != null && !request.books().isEmpty()) {
            List<Book> books = new ArrayList<>();
            for (var bookRequest : request.books()) {
                Book book = Book.builder()
                        .title(bookRequest.title())
                        .genre(bookRequest.genre())
                        .publishedYear(bookRequest.published_year())
                        .author(author)
                        .build();
                books.add(book);
            }
            author.setBooks(books);
        }

        Author savedAuthor = authorRepository.save(author);

        log.info("Author created successfully with id: {}", savedAuthor.getId());
        return ApiResponse.success("Author created successfully", authorMapper.toResponse(savedAuthor));

    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<AuthorDTO.AuthorResponse> getAuthorById(Long id) {

        log.info("Fetching author with id: {}", id);
        Author author = findAuthorById(id);

        return ApiResponse.success("Author fetched successfully", authorMapper.toResponse(author));

    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<List<AuthorDTO.AuthorResponse>> getAllAuthors() {

        log.info("Fetching all authors");
        List<Author> authors = authorRepository.findAll();

        return ApiResponse.success("Authors fetched successfully", authorMapper.toResponseList(authors));

    }

    @Override
    public ApiResponse<AuthorDTO.AuthorResponse> updateAuthor(Long id, AuthorDTO.UpdateAuthorRequest request) {

        log.info("Updating author with id: {}", id);
        Author author = findAuthorById(id);

        authorMapper.updateEntityFromRequest(request, author);
        Author updatedAuthor = authorRepository.save(author);

        log.info("Author updated successfully with id: {}", updatedAuthor.getId());
        return ApiResponse.success("Author updated successfully", authorMapper.toResponse(updatedAuthor));

    }

    @Override
    public void deleteAuthor(Long id) {

        log.info("Deleting author with id: {}", id);
        Author author = findAuthorById(id);

        authorRepository.delete(author);
        log.info("Author deleted successfully with id: {}", id);

    }

    private Author findAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }
}