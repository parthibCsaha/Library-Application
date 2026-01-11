package com.sisimpur.library.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class AuthorDTO {

    public record CreateAuthorRequest(
            @NotBlank(message = "Name is required")
            String name,
            String biography,
            @Valid
            List<BookDTO.BookInAuthorRequest> books
    ) {}

    public record UpdateAuthorRequest(
            String name,
            String biography
    ) {}

    public record AuthorResponse(
            Long id,
            String name,
            String biography
    ) {}

    public record AuthorWithBooksResponse(
            Long id,
            String name,
            String biography,
            List<BookDTO.BookSimpleResponse> books
    ) {}
}
