package com.example.demo321.repository;

import com.example.demo321.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    public Optional<Post> findById(Long id);
    public List<Post> findByDateBefore(LocalDate date);
    public List<Post> findByTextContaining(String text);
}
