package com.facient.post.model.dto;

import lombok.Builder;

import java.util.Map;

@Builder
public record FeedDTO(Long id,
                      String content,
                      Map<String, Integer> reactions,
                      String myReaction) {
}
