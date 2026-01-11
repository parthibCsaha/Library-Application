package com.sisimpur.library.service;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.AuthorDTO;

import java.util.List;

public interface AuthorService {

    ApiResponse<AuthorDTO.AuthorResponse> createAuthor(AuthorDTO.CreateAuthorRequest request);

    ApiResponse<AuthorDTO.AuthorResponse> getAuthorById(Long id);

    ApiResponse<List<AuthorDTO.AuthorResponse>> getAllAuthors();

    ApiResponse<AuthorDTO.AuthorResponse> updateAuthor(Long id, AuthorDTO.UpdateAuthorRequest request);

    void deleteAuthor(Long id);
}