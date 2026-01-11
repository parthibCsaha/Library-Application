package com.sisimpur.library.controller;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.CirculationDTO;
import com.sisimpur.library.service.CirculationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/circulation")
@RequiredArgsConstructor
public class CirculationController {

    private final CirculationService circulationService;

    @PostMapping("/borrow")
    public ResponseEntity<ApiResponse<List<CirculationDTO.CirculationResponse>>> borrowBooks(
            @Valid @RequestBody CirculationDTO.BorrowBooksRequest request) {
        ApiResponse<List<CirculationDTO.CirculationResponse>> responses = circulationService.borrowBooks(request);
        return ResponseEntity.ok(responses);
    }

    @PostMapping("/return")
    public ResponseEntity<ApiResponse<List<CirculationDTO.CirculationResponse>>> returnBooks(
            @Valid @RequestBody CirculationDTO.ReturnBooksRequest request) {
        ApiResponse<List<CirculationDTO.CirculationResponse>> responses = circulationService.returnBooks(request);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/user/{userId}/active")
    public ResponseEntity<ApiResponse<List<CirculationDTO.CirculationResponse>>> getActiveBorrowsByUser(
            @PathVariable Long userId) {
        ApiResponse<List<CirculationDTO.CirculationResponse>> response = circulationService.getActiveBorrowsByUser(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/book/{bookId}/borrower")
    public ResponseEntity<ApiResponse<CirculationDTO.CirculationResponse>> getCurrentBorrowerOfBook(
            @PathVariable Long bookId) {
        ApiResponse<CirculationDTO.CirculationResponse> response = circulationService.getCurrentBorrowerOfBook(bookId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/overdue")
    public ResponseEntity<ApiResponse<List<CirculationDTO.CirculationResponse>>> getOverdueBooks(
            @RequestParam(required = false, defaultValue = "14") Integer days) {
        ApiResponse<List<CirculationDTO.CirculationResponse>> response = circulationService.getOverdueBooks(days);
        return ResponseEntity.ok(response);
    }

}
