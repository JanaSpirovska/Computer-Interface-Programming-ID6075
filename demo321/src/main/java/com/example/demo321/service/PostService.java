package com.example.demo321.service;

import com.example.demo321.entity.Post;
import com.example.demo321.entity.PostComment;
import com.example.demo321.repository.PostCommentRepository;
import com.example.demo321.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PostService {

    private PostRepository postRepository;
    private PostCommentRepository postCommentRepository;

    public PostService(PostRepository postRepository, PostCommentRepository postCommentRepository) {
        this.postRepository = postRepository;
        this.postCommentRepository = postCommentRepository;
    }

    public List<Post> getPostsBeforeDate(LocalDate date) {
        return postRepository.findByDateBefore(date);
    }

    public List<Post> getPostsContainingText(String text) {
        return postRepository.findByTextContaining(text);
    }

    public List<PostComment> getAllCommentsForPostAfterDate(Long postId, LocalDate date) {
        return postCommentRepository.findByPostIdAndDateAfter(postId, date);
    }

    public List<PostComment> getCommentsContainingText(String text) {
        return postCommentRepository.findByTextContaining(text);
    }

    public Post savePost(Post post) {
        return postRepository.save(post);
    }

    public PostComment savePostComment(PostComment comment) {
        return postCommentRepository.save(comment);
    }

    public List<PostComment> savePostComments(List<PostComment> comments) {
        return postCommentRepository.saveAll(comments);
    }

    }

