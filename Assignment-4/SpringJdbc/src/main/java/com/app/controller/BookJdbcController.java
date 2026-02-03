package com.app.controller;

import com.app.dto.BookDto;
import com.app.service.BookJdbcService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jdbc/books")
public class BookJdbcController {

    private final BookJdbcService service;

    public BookJdbcController(BookJdbcService service) {
        this.service = service;
    }

    @PostMapping
    public BookDto add(@RequestBody BookDto dto) {
        return service.save(dto);
    }

    @GetMapping("/{id}")
    public BookDto get(@PathVariable int id) {
        return service.getById(id);
    }

    @GetMapping
    public List<BookDto> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public BookDto update(@PathVariable int id, @RequestBody BookDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Deleted successfully";
    }

    @GetMapping("/author/{author}")
    public List<BookDto> byAuthor(@PathVariable String author) {
        return service.byAuthor(author);
    }

    @GetMapping("/price-range")
    public List<BookDto> range(@RequestParam double min,
                               @RequestParam double max) {
        return service.byPriceRange(min, max);
    }
}
