package com.naveen.library_api.mapper;

import com.naveen.library_api.dto.BookDTO;
import com.naveen.library_api.dto.BookResponseDTO;
import com.naveen.library_api.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface BookMapper {

    Book toEntity(BookDTO dto);

    @Mapping(source = "borrower.id", target = "borrowerId")
    BookResponseDTO toDTO(Book book);
}


