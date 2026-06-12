package com.facient.post.model.dto;


import com.facient.post.utils.enums.ReactionType;

import java.time.LocalDateTime;
import java.util.Map;

public record PostResponse(

        Long id,
        String content,
        String imageUrl,
        Map<ReactionType, Long> reactionSummary,
        ReactionType myReaction,
        Integer commentCount,
        LocalDateTime createdAt
) {
}
