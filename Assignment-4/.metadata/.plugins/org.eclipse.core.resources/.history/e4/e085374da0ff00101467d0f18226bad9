package com.app.service;

import com.app.dto.BookDto;
import com.app.entity.Book;
import com.app.mapper.BookMapper;
import com.app.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public BookDto addBook(BookDto dto) {
        Book book = BookMapper.toEntity(dto);
        Book saved = repo.save(book);
        return BookMapper.toDto(saved);
    }

    // READ BY ID
    public BookDto getBook(Integer id) {
        Book book = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
        return BookMapper.toDto(book);
    }

    // READ ALL
    public List<BookDto> getAllBooks() {
        return repo.findAll()
                .stream()
                .map(BookMapper::toDto)
                .collect(Collectors.toList());
    }

    // DELETE
    public void deleteBook(Integer id) {
        repo.deleteById(id);
    }

    // DERIVED / CUSTOM
    public List<BookDto> byAuthor(String author) {
        return repo.findByAuthor(author)
                .stream().map(BookMapper::toDto).toList();
    }

    public List<BookDto> byCategory(String category) {
        return repo.findByCategory(category)
                .stream().map(BookMapper::toDto).toList();
    }

    public List<BookDto> byPriceLess(Double price) {
        return repo.findByPriceLessThan(price)
                .stream().map(BookMapper::toDto).toList();
    }

    public List<BookDto> search(String keyword) {
        return repo.searchByTitle(keyword)
                .stream().map(BookMapper::toDto).toList();
    }

    public List<BookDto> priceRange(double min, double max) {
        return repo.findByPriceRange(min, max)
                .stream().map(BookMapper::toDto).toList();
    }
}
