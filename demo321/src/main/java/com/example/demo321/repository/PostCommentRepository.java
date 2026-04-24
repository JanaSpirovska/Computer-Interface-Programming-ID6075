package com.example.demo321.repository;


import com.example.demo321.entity.PostComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;;

@Repository
public interface PostCommentRepository extends JpaRepository<PostComment, Long> {

    public Optional<PostComment> findById(Long id);
    public List<PostComment> findByPostIdAndDateAfter(Long postId, LocalDate Date);
    public List<PostComment> findByTextContaining(String keyword);
}
