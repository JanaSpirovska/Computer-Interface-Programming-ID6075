package com.example.demoLibrary.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@Entity
public class Bookstore {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "bookstore", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Book> books;

    public Bookstore() {
    }

    public Bookstore(String name, String address) {
        this.name = name;
        this.address = address;
        books = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Book> getBooks() {
        return books;
    }
}
