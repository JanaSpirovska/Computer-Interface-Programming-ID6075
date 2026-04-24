package com.example.demoLibrary.repository;

import com.example.demoLibrary.entity.Bookstore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookstoreRepository extends JpaRepository<Bookstore, Long> {

    public Optional<Bookstore> findById(Long id);
    public Optional<Bookstore> findByNameAndAddress(String name, String address);
    public Optional<Bookstore>findByBooks_Id(Long id);
}
