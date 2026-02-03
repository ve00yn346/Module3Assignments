package com.app.controller;

import com.app.dto.BookDto;
import com.app.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BookDto> add(@RequestBody BookDto dto) {
        return ResponseEntity.status(201).body(service.addBook(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> get(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getBook(id));
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> getAll() {
        return ResponseEntity.ok(service.getAllBooks());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        service.deleteBook(id);
        return ResponseEntity.ok("Book deleted");
    }

    // SEARCHES
    @GetMapping("/author/{author}")
    public List<BookDto> byAuthor(@PathVariable String author) {
        return service.byAuthor(author);
    }

    @GetMapping("/category/{category}")
    public List<BookDto> byCategory(@PathVariable String category) {
        return service.byCategory(category);
    }

    @GetMapping("/price/less/{price}")
    public List<BookDto> byPrice(@PathVariable Double price) {
        return service.byPriceLess(price);
    }

    @GetMapping("/search/{keyword}")
    public List<BookDto> search(@PathVariable String keyword) {
        return service.search(keyword);
    }

    @GetMapping("/price-range")
    public List<BookDto> range(@RequestParam double min,
                               @RequestParam double max) {
        return service.priceRange(min, max);
    }
}
