package com.example.demoLibrary.controller;

import com.example.demoLibrary.entity.Book;
import com.example.demoLibrary.entity.Bookstore;
import com.example.demoLibrary.service.BookService;
import com.example.demoLibrary.service.BookstoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/library")
public class BookstoreController {

    @Autowired
    private BookstoreService bookstoreService;

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Bookstore> getAllBookstores() {
        return bookstoreService.getAllBookstores();
    }

    @GetMapping("/{id}")
    public Optional<Bookstore> getBookstoreById(@PathVariable Long id) {
        return bookstoreService.getBookstoreById(id);
    }

    @PostMapping
    public Bookstore createNewBookstore(@RequestBody Bookstore bookstore) {
        return bookstoreService.createBookstore(bookstore);
    }

    @PostMapping("/{bookstoreId}")
    public ResponseEntity<Bookstore> updateBookstore(@PathVariable Long bookstoreId, @RequestBody Bookstore bookstore) {
        try {
            return ResponseEntity.ok(bookstoreService.updateBookstore(bookstoreId, bookstore));
         } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
        }

    @DeleteMapping("/{bookstoreId}")
    public void deleteBookstore(@PathVariable Long bookstoreId) {
        bookstoreService.deleteExistingBookstore(bookstoreId);
    }

    @PostMapping("/{bookstoreId}/books")
    public Bookstore addExistingBookToBookstore(@PathVariable Long bookstoreId, @RequestBody Book book) {
        return bookstoreService.addBookToExistingBookstore(bookstoreId, book);
    }




}
