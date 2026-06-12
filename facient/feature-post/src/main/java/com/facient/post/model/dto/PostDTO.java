package com.facient.post.model.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record PostDTO(Long id,
                      Long userId,
                      String content,
                      String imageUrl,
                      Integer likeCount,
                      Integer commentCount,
                      LocalDateTime createdAt
) {
}
