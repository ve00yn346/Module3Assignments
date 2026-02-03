package com.app.mapper;

import com.app.dto.BookDto;
import com.app.entity.Book;

public class BookMapper {

    public static Book toEntity(BookDto dto) {
        Book b = new Book();
        b.setId(dto.getId());
        b.setTitle(dto.getTitle());
        b.setAuthor(dto.getAuthor());
        b.setPrice(dto.getPrice());
        return b;
    }

    public static BookDto toDto(Book b) {
        return new BookDto(
                b.getId(),
                b.getTitle(),
                b.getAuthor(),
                b.getPrice()
        );
    }
}
