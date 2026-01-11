package com.sisimpur.library.mapper;

import com.sisimpur.library.dto.BookDTO;
import com.sisimpur.library.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface BookMapper {

    @Mapping(target = "authorId", source = "author.id")
    @Mapping(target = "authorName", source = "author.name")
    @Mapping(target = "publishedYear", source = "publishedYear")
    @Mapping(target = "available", ignore = true)
    BookDTO.BookResponse toResponse(Book book);

    @Mapping(target = "author", ignore = true)
    @Mapping(target = "publishedYear", source = "published_year")
    Book toEntity(BookDTO.CreateBookRequest request);

    @Mapping(target = "author", ignore = true)
    @Mapping(target = "publishedYear", source = "published_year")
    void updateEntityFromRequest(BookDTO.UpdateBookRequest request, @MappingTarget Book book);
}