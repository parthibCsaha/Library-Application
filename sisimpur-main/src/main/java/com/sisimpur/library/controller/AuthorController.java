package com.sisimpur.library.controller;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.AuthorDTO;
import com.sisimpur.library.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<ApiResponse<AuthorDTO.AuthorResponse>> createAuthor(@Valid @RequestBody AuthorDTO.CreateAuthorRequest request) {
        ApiResponse<AuthorDTO.AuthorResponse> response = authorService.createAuthor(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AuthorDTO.AuthorResponse>> getAuthorById(@PathVariable Long id) {
        ApiResponse<AuthorDTO.AuthorResponse> response = authorService.getAuthorById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AuthorDTO.AuthorResponse>>> getAllAuthors() {
        ApiResponse<List<AuthorDTO.AuthorResponse>> responses = authorService.getAllAuthors();
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AuthorDTO.AuthorResponse>> updateAuthor(
            @PathVariable Long id,
            @Valid @RequestBody AuthorDTO.UpdateAuthorRequest request) {
        ApiResponse<AuthorDTO.AuthorResponse> response = authorService.updateAuthor(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.ok(ApiResponse.empty("Author deleted successfully"));
    }
}