package com.sisimpur.library.controller;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.UserDTO;
import com.sisimpur.library.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserDTO.UserResponse>> createUser(@Valid @RequestBody UserDTO.CreateUserRequest request) {
        ApiResponse<UserDTO.UserResponse> response = userService.createUser(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO.UserResponse>> getUserById(@PathVariable Long id) {
        ApiResponse<UserDTO.UserResponse> response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO.UserResponse>>> getAllUsers() {
        ApiResponse<List<UserDTO.UserResponse>> responses = userService.getAllUsers();
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO.UserResponse>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserDTO.UpdateUserRequest request) {
        ApiResponse<UserDTO.UserResponse> response = userService.updateUser(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.empty("User deleted successfully"));
    }
}
