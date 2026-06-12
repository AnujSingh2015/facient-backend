package com.facient.post.service;

import com.facient.auth.model.entity.User;
import com.facient.auth.repository.UserRepository;
import com.facient.common.exception.customexception.AccessDeniedException;
import com.facient.post.model.dto.CommentDTO;
import com.facient.post.model.entity.Comment;
import com.facient.post.model.entity.Post;
import com.facient.post.model.request.CommentRequest;
import com.facient.post.model.request.UpdateCommentRequest;
import com.facient.post.repository.CommentRepository;
import com.facient.post.repository.PostRepository;
import com.facient.post.utils.mapper.PostMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@RequiredArgsConstructor
@Service
public class CommentService {
    private static final Logger LOGGER = LoggerFactory.getLogger(CommentService.class);

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @Transactional
    public CommentDTO addComment(
            Long userId,
            CommentRequest request) {
        LOGGER.info("Adding comment from User Id: {}",userId);
        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Comment parent = null;
        if(null != request.getParentCommentId()) {
            parent = commentRepository.findById(request.getParentCommentId()
            ).orElseThrow();
        }

        Comment comment = Comment.builder()
                .post(post)
                .user(user)
                .commentText(request.getContent())
                .parentComment(parent)
                .createdAt(LocalDateTime.now())
                .build();

        Comment saved =
                commentRepository.save(comment);

        postRepository.incrementCommentCount(
                request.getPostId());

        return PostMapper.toDto(saved);
    }

    public List<CommentDTO> getComments(
            Long postId) {
        LOGGER.info("fetching comments for post id: {}",postId);
        return commentRepository
                .findByPostIdOrderByCreatedAtDesc(postId)
                .stream()
                .map(PostMapper::toDto)
                .toList();
    }

    @Transactional
    public CommentDTO updateComment(
            Long commentId,
            UpdateCommentRequest request,
            Long currentUserId) {

        Comment comment = commentRepository
                .findById(commentId)
                .orElseThrow(() ->
                        new RuntimeException("Comment not found"));

        if (!comment.getUser().getId().equals(currentUserId)) {
            throw new AccessDeniedException("You are not authorized to update this comment");
        }

        if (request.getContent() != null) {
            comment.setCommentText(request.getContent());
        }

        return PostMapper.toDto(comment);
    }

}