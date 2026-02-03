package com.app.repository;

import com.app.entity.Book;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class BookRepository {

    private final Map<Integer, Book> store = new HashMap<>();
 // Integer++ = danger  (2 threads ek hi time pe ghus sakte hain)
 // AtomicInteger = ek hi time me ek hi kaam 
 // Isliye ID generate karne ke liye AtomicInteger use kiya
    private final AtomicInteger counter = new AtomicInteger(1);

    public Book save(Book book) {
        if (book.getId() == null) {
            book.setId(counter.getAndIncrement());
        }
        store.put(book.getId(), book);
        return book;
    }

    public Book findById(Integer id) {
        return store.get(id);
    }

    public List<Book> findAll() {
        return new ArrayList<>(store.values());
    }

    public void deleteById(Integer id) {
        store.remove(id);
    }

    public List<Book> findByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : store.values()) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }
        return result;
    }
}
