package com.sisimpur.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class BookDTO {

    public record CreateBookRequest(
            @NotBlank(message = "Title is required")
            @Size(max = 255, message = "Title must not exceed 255 characters")
            String title,

            @NotNull(message = "Author ID is required")
            @Positive(message = "Author ID must be positive")
            Long author_id,

            @Size(max = 100, message = "Genre must not exceed 100 characters")
            String genre,

            Integer published_year
    ) {}

    public record UpdateBookRequest(
            String title,
            @Positive(message = "Author ID must be positive")
            Long author_id,
            @Size(max = 100, message = "Genre must not exceed 100 characters")
            String genre,
            Integer published_year
    ) {}

    public record BookResponse(
            Long id,
            String title,
            Long authorId,
            String authorName,
            String genre,
            Integer publishedYear,
            boolean available
    ) {}

    public record BookSimpleResponse(
            Long id,
            String title,
            String genre,
            Integer publishedYear
    ) {}

    public record BookInAuthorRequest(
            @NotBlank(message = "Title is required")
            String title,
            String genre,
            Integer published_year
    ) {}
}