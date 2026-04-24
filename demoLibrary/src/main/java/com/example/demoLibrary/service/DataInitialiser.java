package com.example.demoLibrary.service;

import com.example.demoLibrary.entity.Book;
import com.example.demoLibrary.entity.Bookstore;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.example.demoLibrary.repository.BookRepository;
import com.example.demoLibrary.repository.BookstoreRepository;

import java.util.List;

@Configuration
public class DataInitialiser {
    @Bean
    CommandLineRunner initDatabase(BookRepository bookRepository, BookstoreRepository bookstoreRepository) {
        return new CommandLineRunner() {
            @Override
            public void run(String... args) throws Exception {
                List<Bookstore> savedBookstores = bookstoreRepository.saveAll(List.of(
                        new Bookstore("First Bookstore", "address1"),
                        new Bookstore("First Bookstore", "address2")
                        )
                );

                List<Book> savedBooks = bookRepository.saveAll(List.of(
                        new Book("Book 1", "Author", savedBookstores.get(0)),
                        new Book("Book 2", "Author", savedBookstores.get(0)),
                        new Book("Book 3", "Author", savedBookstores.get(1)),
                new Book("Book 4", "Author", savedBookstores.get(1))

                ));
            }
        };

    }
}
