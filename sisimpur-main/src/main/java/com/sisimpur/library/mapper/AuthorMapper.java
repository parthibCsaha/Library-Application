package com.sisimpur.library.mapper;

import com.sisimpur.library.dto.AuthorDTO;
import com.sisimpur.library.model.Author;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {BookMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface AuthorMapper {

    @Mapping(target = "biography", source = "bio")
    AuthorDTO.AuthorResponse toResponse(Author author);

    List<AuthorDTO.AuthorResponse> toResponseList(List<Author> authors);

    @Mapping(target = "bio", source = "biography")
    Author toEntity(AuthorDTO.CreateAuthorRequest request);

    @Mapping(target = "bio", source = "biography")
    void updateEntityFromRequest(AuthorDTO.UpdateAuthorRequest request, @MappingTarget Author author);

}