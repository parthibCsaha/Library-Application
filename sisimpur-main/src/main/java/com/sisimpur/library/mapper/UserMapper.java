package com.sisimpur.library.mapper;

import com.sisimpur.library.dto.UserDTO;
import com.sisimpur.library.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {

    UserDTO.UserResponse toResponse(User user);

    User toEntity(UserDTO.CreateUserRequest request);

    void updateEntityFromRequest(UserDTO.UpdateUserRequest request, @MappingTarget User user);
}