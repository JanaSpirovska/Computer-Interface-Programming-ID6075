package com.example.demo321.service;

import com.example.demo321.entity.Post;
import com.example.demo321.entity.PostComment;
import com.example.demo321.repository.PostRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DatabaseInitialiser {

    @Bean
    CommandLineRunner initDatabase(PostService postService, PostRepository postRepository) {
        return new CommandLineRunner() {
            @Override
            public void run(String... args) throws Exception {
                Post post1 = new Post("First Post", LocalDate.of(2026, 01,24));
                Post post2 = new Post("Second Post", LocalDate.of(2026, 04,24));
                postService.savePost(post1);
                postService.savePost(post2);


                List<PostComment> comments = postService.savePostComments(List.of(
                        new PostComment("First comment for first Post", LocalDate.of(2026,01,24), post1),
                        new PostComment("First comment for second post", LocalDate.of(2026, 04, 24), post2),
                        new PostComment("Second comment for second Post", LocalDate.of(2026,01,24), post1)
                ));


                postService.getPostsBeforeDate(LocalDate.of(2026,04,01)).forEach(
                        post -> System.out.println(post.getText())
                );

                postService.getPostsContainingText("First");
                postService.getAllCommentsForPostAfterDate(post2.getId(),LocalDate.of(2026,02,02)).forEach(
                   postComment -> System.out.println(postComment.getText())
                );

                postService.getCommentsContainingText("Second").forEach(comment ->
                        System.out.println(comment.getText()));

                }
            };
        }
    }

