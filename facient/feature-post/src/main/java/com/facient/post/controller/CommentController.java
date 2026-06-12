package com.facient.post.controller;


import com.facient.post.model.dto.CommentDTO;
import com.facient.auth.service.AuthService;
import com.facient.post.model.request.CommentRequest;
import com.facient.post.model.request.UpdateCommentRequest;
import com.facient.post.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/comments")
@RequiredArgsConstructor
@RestController
public class CommentController {
    private static final Logger LOGGER = LoggerFactory.getLogger(CommentController.class);

    private final CommentService commentService;
    private final AuthService authService;

    @PostMapping
    public ResponseEntity<CommentDTO> addComment(@RequestBody CommentRequest request) {

        Long userId = authService.getCurrentUserId();

        LOGGER.info("Adding comment by userId={}, postId={} content={} ", userId, request.getPostId(), request.getContent());

        CommentDTO response = commentService.addComment(userId, request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<List<CommentDTO>> getComments(@PathVariable Long postId) {

        LOGGER.info("Fetching all comments for postId = {}", postId);

        List<CommentDTO> comments = commentService.getComments(postId);

        return ResponseEntity.ok(comments);
    }

    @PatchMapping("/{commentId}")
    public ResponseEntity<CommentDTO> updateComment(
            @PathVariable Long commentId,
            @RequestBody UpdateCommentRequest request) {
        Long currentUserId = authService.getCurrentUserId();

        return ResponseEntity.ok(
                commentService.updateComment(
                        commentId,
                        request, currentUserId));
    }
}