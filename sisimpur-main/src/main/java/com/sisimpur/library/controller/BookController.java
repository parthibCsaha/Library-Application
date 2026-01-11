package com.sisimpur.library.controller;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.BookDTO;
import com.sisimpur.library.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<ApiResponse<BookDTO.BookResponse>> createBook(@Valid @RequestBody BookDTO.CreateBookRequest request) {
        ApiResponse<BookDTO.BookResponse> response = bookService.createBook(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDTO.BookResponse>> getBookById(@PathVariable Long id) {
        ApiResponse<BookDTO.BookResponse> response = bookService.getBookById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BookDTO.BookResponse>>> getAllBooks() {
        ApiResponse<List<BookDTO.BookResponse>> responses = bookService.getAllBooks();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<BookDTO.BookResponse>>> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Boolean available) {
        ApiResponse<List<BookDTO.BookResponse>> responses = bookService.searchBooks(title, author, genre, year, available);
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDTO.BookResponse>> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.UpdateBookRequest request) {
        ApiResponse<BookDTO.BookResponse> response = bookService.updateBook(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok(ApiResponse.empty("Book deleted successfully"));
    }
}