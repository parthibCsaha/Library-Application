package com.sisimpur.library.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class CirculationDTO {

    public record BorrowBooksRequest(
            @NotNull(message = "User ID is required")
            @Positive(message = "User ID must be positive")
            Long user_id,
            @NotEmpty(message = "Book IDs cannot be empty")
            List<@NotNull @Positive Long> book_ids
    ) {}

    public record ReturnBooksRequest(
            @NotNull(message = "User ID is required")
            @Positive(message = "User ID must be positive")
            Long user_id,
            @NotEmpty(message = "Book IDs cannot be empty")
            List<@NotNull @Positive Long> book_ids
    ) {}

    public record CirculationResponse(
            Long id,
            Long userId,
            String userName,
            Long bookId,
            String bookTitle,
            String borrowedDate,
            String returnedDate
    ) {}
}