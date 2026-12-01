package com.bookloop.bookloop_api.mapper;

import com.bookloop.bookloop_api.dto.BookDTO;
import com.bookloop.bookloop_api.entitis.Book;
import org.mapstruct.Mapper;

@Mapper
public interface BookMapper {
    BookDTO toDTO(Book entity);
    Book toEntity(BookDTO dto);
}
