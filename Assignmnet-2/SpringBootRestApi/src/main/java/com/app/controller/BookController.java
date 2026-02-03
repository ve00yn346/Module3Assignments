package com.app.controller;

import com.app.dto.BookDto;
import com.app.entity.Book;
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
    public ResponseEntity<Book> addBook(@RequestBody BookDto dto) {
        Book savedBook = service.addBook(dto);
        return ResponseEntity.status(201).body(savedBook); // 201 CREATED
    }

   

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Integer id) {
        Book book = service.getBook(id);
        return ResponseEntity.ok(book); // 200 OK
    }



    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = service.getAllBooks();
        return ResponseEntity.ok(books);
    }

   

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Integer id,
                                           @RequestBody BookDto dto) {
        Book updatedBook = service.updateBook(id, dto);
        return ResponseEntity.ok(updatedBook);
    }

    

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Integer id) {
        service.deleteBook(id);
        return ResponseEntity.ok("Book deleted successfully");
    }

  

    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchByAuthor(@RequestParam String author) {
        List<Book> books = service.searchByAuthor(author);
        return ResponseEntity.ok(books);
    }
}
