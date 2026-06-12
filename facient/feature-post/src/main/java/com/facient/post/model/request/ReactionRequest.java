package com.facient.post.model.request;


import com.facient.post.utils.enums.ReactionType;


public record ReactionRequest(
        ReactionType reactionType
) {
}