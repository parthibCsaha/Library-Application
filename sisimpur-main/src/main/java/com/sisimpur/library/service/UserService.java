package com.sisimpur.library.service;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.BookDTO;
import com.sisimpur.library.dto.UserDTO;

import java.util.List;

public interface UserService {

    ApiResponse<UserDTO.UserResponse> createUser(UserDTO.CreateUserRequest request);

    ApiResponse<UserDTO.UserResponse> getUserById(Long id);

    ApiResponse<List<UserDTO.UserResponse>> getAllUsers();

    ApiResponse<UserDTO.UserResponse> updateUser(Long id, UserDTO.UpdateUserRequest request);

    void deleteUser(Long id);
}