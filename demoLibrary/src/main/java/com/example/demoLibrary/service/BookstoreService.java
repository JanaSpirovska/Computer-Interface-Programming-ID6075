package com.example.demoLibrary.service;


import com.example.demoLibrary.entity.Book;
import com.example.demoLibrary.entity.Bookstore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demoLibrary.repository.BookRepository;
import com.example.demoLibrary.repository.BookstoreRepository;


import java.util.List;
import java.util.Optional;

@Service
public class BookstoreService {

    @Autowired
    private BookstoreRepository bookstoreRepository;
    @Autowired
    private BookRepository bookRepository;

    public List<Bookstore> getAllBookstores() {
        return bookstoreRepository.findAll();
    }

    public Optional<Bookstore> getBookstoreById(Long id) {
        return bookstoreRepository.findById(id);
    }

    public Bookstore createBookstore(Bookstore bookstore) {
        return bookstoreRepository.save(bookstore);
    }

    public Bookstore updateBookstore(Long bookstoreId, Bookstore bookstoreDetails) {
        return bookstoreRepository.findById(bookstoreId).map(bookstore ->
        {
          bookstore.setName(bookstoreDetails.getName());
          bookstore.setAddress(bookstoreDetails.getAddress());
          return bookstoreRepository.save(bookstore);
        }).orElseThrow(() -> new RuntimeException("Bookstore not found"));
    }

    public void deleteExistingBookstore(Long bookstoreId) {
        bookstoreRepository.deleteById(bookstoreId);
    }

    public Bookstore addBookToExistingBookstore(Long bookstoreId, Book book) {
        return bookstoreRepository.findById(bookstoreId).map(bookstore ->
        {
          bookstore.getBooks().add(book);
          book.setBookstore(bookstore);
          bookRepository.save(book);
          return bookstoreRepository.save(bookstore);
        }).orElseThrow(() -> new RuntimeException("Bookstore not found"));
    }

    public void removeBookFromBookstore(Long bookstoreId, Long bookId ) {
        bookstoreRepository.findById(bookstoreId).ifPresent(bookstore -> {
                 Book book = bookRepository.findById(bookId).get();
                 bookstore.getBooks().remove(book);
                 bookstoreRepository.save(bookstore);
                 bookRepository.deleteById(bookId);
                });
    }

}
