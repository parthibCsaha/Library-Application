package com.sisimpur.library.service;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.BookDTO;

import java.util.List;

public interface BookService {

    ApiResponse<BookDTO.BookResponse> createBook(BookDTO.CreateBookRequest request);

    ApiResponse<BookDTO.BookResponse> getBookById(Long id);

    ApiResponse<List<BookDTO.BookResponse>> getAllBooks();

    ApiResponse<BookDTO.BookResponse> updateBook(Long id, BookDTO.UpdateBookRequest request);

    void deleteBook(Long id);

    ApiResponse<List<BookDTO.BookResponse>> searchBooks(String title, String authorName, String genre, Integer publishedYear, Boolean available);
}