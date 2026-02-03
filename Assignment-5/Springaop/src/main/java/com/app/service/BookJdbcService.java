package com.app.service;

import com.app.dto.BookDto;
import com.app.entity.Book;

import com.app.mapper.BookMapper;
import com.app.repository.BookJdbcDao;
import com.app.repository.BookNamedDao;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookJdbcService {

    private final BookJdbcDao dao;
    private final BookNamedDao namedDao;

    public BookJdbcService(BookJdbcDao dao, BookNamedDao namedDao) {
        this.dao = dao;
        this.namedDao = namedDao;
    }

    public BookDto save(BookDto dto) {
        Book b = BookMapper.toEntity(dto);
        b.setIsbn("ISBN-" + System.currentTimeMillis());
        dao.save(b);
        return dto;
    }

    public BookDto getById(int id) {
        return BookMapper.toDto(dao.findById(id));
    }

    public List<BookDto> getAll() {
        return dao.findAll()
                .stream()
                .map(BookMapper::toDto)
                .collect(Collectors.toList());
    }

    public BookDto update(int id, BookDto dto) {
        Book b = BookMapper.toEntity(dto);
        b.setId(id);
        b.setIsbn("UPDATED");
        dao.update(b);
        return dto;
    }

    public void delete(int id) {
        dao.delete(id);
    }

    public List<BookDto> byAuthor(String author) {
        return namedDao.findByAuthor(author)
                .stream().map(BookMapper::toDto).toList();
    }

    public List<BookDto> byPriceRange(double min, double max) {
        return namedDao.findByPriceRange(min, max)
                .stream().map(BookMapper::toDto).toList();
    }
}
