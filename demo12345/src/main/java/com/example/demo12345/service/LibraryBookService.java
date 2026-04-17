package com.example.demo12345.service;

import com.example.demo12345.model.Book;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibraryBookService {
    private List<Book> books;

    public LibraryBookService(@Value("#{'${library.books}'.split(',')}") List<String> books) {
        this.books = books.stream().map(entry -> {
            String[] parts = entry.split("\\|");
            return new Book(parts[0],parts[1]);
        }).collect(Collectors.toList()); ;
    }

    public List<Book> getAvailableBooks() {
        return books.stream().filter(book -> !book.isReserved()).collect(Collectors.toList());
    }
}
