package com.facient.post.repository;

import com.facient.post.model.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface CommentRepository
        extends JpaRepository<Comment, Long> {

    List<Comment> findByPostIdOrderByCreatedAtDesc(Long postId);

    long countByPostId(Long postId);
}
