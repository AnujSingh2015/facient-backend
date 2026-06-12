package com.facient.post.model.dto;

import com.facient.post.utils.enums.ReactionType;

import java.util.Map;

public record ReactionSummaryDTO(
        Map<ReactionType, Long> reactions,
        ReactionType myReaction
) {
}
