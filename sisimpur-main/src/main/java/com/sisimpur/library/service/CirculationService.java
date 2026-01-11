package com.sisimpur.library.service;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.CirculationDTO;

import java.util.List;

public interface CirculationService {

    ApiResponse<List<CirculationDTO.CirculationResponse>> borrowBooks(CirculationDTO.BorrowBooksRequest request);

    ApiResponse<List<CirculationDTO.CirculationResponse>> returnBooks(CirculationDTO.ReturnBooksRequest request);

    ApiResponse<List<CirculationDTO.CirculationResponse>> getActiveBorrowsByUser(Long userId);

    ApiResponse<CirculationDTO.CirculationResponse> getCurrentBorrowerOfBook(Long bookId);

    ApiResponse<List<CirculationDTO.CirculationResponse>> getOverdueBooks(Integer days);


}