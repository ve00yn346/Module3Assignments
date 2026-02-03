package com.app.repository;
import com.app.mapper.BookRowMapper;
import com.app.entity.Book;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class BookNamedDao {

    private final NamedParameterJdbcTemplate named;

    public BookNamedDao(NamedParameterJdbcTemplate named) {
        this.named = named;
    }

    public List<Book> findByAuthor(String author) {
        return named.query(
            "SELECT * FROM books_jdbc WHERE author = :author",
            Map.of("author", author),
            new BookRowMapper()
        );
    }

    public List<Book> findByPriceRange(double min, double max) {
        return named.query(
            "SELECT * FROM books_jdbc WHERE price BETWEEN :min AND :max",
            Map.of("min", min, "max", max),
            new BookRowMapper()
        );
    }
}
