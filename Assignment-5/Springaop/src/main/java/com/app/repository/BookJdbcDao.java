package com.app.repository;
import com.app.mapper.BookRowMapper;

import com.app.entity.Book;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookJdbcDao {

    private final JdbcTemplate jdbc;

    public BookJdbcDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public int save(Book b) {
        return jdbc.update(
            "INSERT INTO books_jdbc(title, author, price, isbn) VALUES (?, ?, ?, ?)",
            b.getTitle(), b.getAuthor(), b.getPrice(), b.getIsbn()
        );
    }

    public Book findById(int id) {
        return jdbc.queryForObject(
            "SELECT * FROM books_jdbc WHERE id = ?",
            new com.app.mapper.BookRowMapper(),
            id
        );
    }

    public List<Book> findAll() {
        return jdbc.query(
            "SELECT * FROM books_jdbc",
            new BookRowMapper()
        );
    }

    public int update(Book b) {
        return jdbc.update(
            "UPDATE books_jdbc SET title=?, author=?, price=?, isbn=? WHERE id=?",
            b.getTitle(), b.getAuthor(), b.getPrice(), b.getIsbn(), b.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update(
            "DELETE FROM books_jdbc WHERE id=?",
            id
        );
    }
}
