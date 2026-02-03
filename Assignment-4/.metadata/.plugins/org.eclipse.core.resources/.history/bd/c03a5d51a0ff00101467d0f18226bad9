package com.app.repository;

import com.app.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {

    List<Book> findByAuthor(String author);

    List<Book> findByCategory(String category);

    List<Book> findByPriceLessThan(Double price);

    @Query("SELECT b FROM Book b WHERE b.title LIKE %:keyword%")
    List<Book> searchByTitle(String keyword);

    @Query(
        value = "SELECT * FROM books WHERE price BETWEEN ?1 AND ?2",
        nativeQuery = true
    )
    List<Book> findByPriceRange(double min, double max);
}










//package com.app.repository;
//
//import com.app.entity.Book;
//import org.springframework.stereotype.Repository;
//
//import java.util.*;
//import java.util.concurrent.atomic.AtomicInteger;
//
//@Repository
//public class BookRepository {
//
//    private final Map<Integer, Book> store = new HashMap<>();
// // Integer++ = danger  (2 threads ek hi time pe ghus sakte hain)
// // AtomicInteger = ek hi time me ek hi kaam 
// // Isliye ID generate karne ke liye AtomicInteger use kiya
//    private final AtomicInteger counter = new AtomicInteger(1);
//
//    public Book save(Book book) {
//        if (book.getId() == null) {
//            book.setId(counter.getAndIncrement());
//        }
//        store.put(book.getId(), book);
//        return book;
//    }
//
//    public Book findById(Integer id) {
//        return store.get(id);
//    }
//
//    public List<Book> findAll() {
//        return new ArrayList<>(store.values());
//    }
//
//    public void deleteById(Integer id) {
//        store.remove(id);
//    }
//
//    public List<Book> findByAuthor(String author) {
//        List<Book> result = new ArrayList<>();
//        for (Book book : store.values()) {
//            if (book.getAuthor().equalsIgnoreCase(author)) {
//                result.add(book);
//            }
//        }
//        return result;
//    }
//}
