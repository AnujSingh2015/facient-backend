package com.facient.post.model.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CommentDTO(Long id,
                         Long postId,
                         Long userId,
                         String commentText,
                         LocalDateTime createdAt) {
}
