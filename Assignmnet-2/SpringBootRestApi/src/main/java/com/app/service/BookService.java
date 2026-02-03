package com.app.service;

import com.app.dto.BookDto;
import com.app.entity.Book;
import com.app.exception.BookNotFoundException;
import com.app.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public Book addBook(BookDto dto) {
        validate(dto);
        Book book = new Book(null, dto.getTitle(), dto.getAuthor(), dto.getPrice());
        return repo.save(book);
    }

    public Book updateBook(Integer id, BookDto dto) {
        Book existing = getBook(id);
        validate(dto);

        existing.setTitle(dto.getTitle());
        existing.setAuthor(dto.getAuthor());
        existing.setPrice(dto.getPrice());

        return repo.save(existing);
    }

    public Book getBook(Integer id) {
        Book book = repo.findById(id);
        if (book == null) {
            throw new BookNotFoundException("Book not found with id " + id);
        }
        return book;
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public void deleteBook(Integer id) {
        getBook(id); // validation
        repo.deleteById(id);
    }

    public List<Book> searchByAuthor(String author) {
        return repo.findByAuthor(author);
    }

    private void validate(BookDto dto) {
        if (dto.getTitle() == null || dto.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (dto.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
    }
}
