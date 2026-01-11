package com.sisimpur.library.service.impl;

import com.sisimpur.library.dto.ApiResponse;
import com.sisimpur.library.dto.UserDTO;
import com.sisimpur.library.exception.DuplicateResourceException;
import com.sisimpur.library.exception.ResourceNotFoundException;
import com.sisimpur.library.mapper.UserMapper;
import com.sisimpur.library.model.User;
import com.sisimpur.library.repository.UserRepository;
import com.sisimpur.library.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public ApiResponse<UserDTO.UserResponse> createUser(UserDTO.CreateUserRequest request) {

        log.info("Creating user with email: {}", request.email());

        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("User with email " + request.email() + " already exists");
        }

        User user = userMapper.toEntity(request);
        User savedUser = userRepository.save(user);

        log.info("User created successfully with id: {}", savedUser.getId());
        return ApiResponse.success("User created successfully", userMapper.toResponse(savedUser));

    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<UserDTO.UserResponse> getUserById(Long id) {

        log.info("Fetching user with id: {}", id);
        User user = findUserById(id);

        return ApiResponse.success("User fetched successfully", userMapper.toResponse(user));

    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<List<UserDTO.UserResponse>> getAllUsers() {

        log.info("Fetching all users");
        List<User> users = userRepository.findAll();

        List<UserDTO.UserResponse> responses = users.stream()
                .map(userMapper::toResponse)
                .toList();

        return ApiResponse.success("Users fetched successfully", responses);

    }

    @Override
    public ApiResponse<UserDTO.UserResponse> updateUser(Long id, UserDTO.UpdateUserRequest request) {

        log.info("Updating user with id: {}", id);
        User user = findUserById(id);

        if (request.email() != null && !request.email().equals(user.getEmail())) {
            if (userRepository.existsByEmail(request.email())) {
                throw new DuplicateResourceException("User with email " + request.email() + " already exists");
            }
        }

        userMapper.updateEntityFromRequest(request, user);
        User updatedUser = userRepository.save(user);

        log.info("User updated successfully with id: {}", updatedUser.getId());
        return ApiResponse.success("User updated successfully", userMapper.toResponse(updatedUser));

    }

    @Override
    public void deleteUser(Long id) {
        log.info("Deleting user with id: {}", id);
        User user = findUserById(id);
        userRepository.delete(user);
        log.info("User deleted successfully with id: {}", id);
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
}