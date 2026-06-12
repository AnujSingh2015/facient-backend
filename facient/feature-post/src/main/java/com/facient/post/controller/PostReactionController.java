package com.facient.post.controller;



import com.facient.post.model.dto.ReactionSummaryDTO;
import com.facient.post.model.request.ReactionRequest;
import com.facient.post.service.PostReactionService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RequestMapping("/api/posts/{postId}/reactions")
@RequiredArgsConstructor
@RestController
public class PostReactionController {

    private static final Logger LOGGER = LoggerFactory.getLogger(PostReactionController.class);

    private final PostReactionService reactionService;

    @PostMapping()
    public ResponseEntity<Map<String, String>> reactToPost(
            @PathVariable Long postId,
            @RequestBody ReactionRequest request) {

        LOGGER.info("Adding reaction for postId={}, type={}", postId, request.reactionType());

        reactionService.reactToPost(postId, request);

        return ResponseEntity.ok(
                Map.of("message", "Reaction added successfully")
        );
    }

    @DeleteMapping("/{reactionId}")
    public ResponseEntity<Map<String, String>> removeReaction(
            @PathVariable Long postId,
            @PathVariable Long reactionId) {

        LOGGER.info("Removing reaction for postId={}", postId);

        reactionService.removeReaction(postId);

        return ResponseEntity.ok(
                Map.of("message", "Reaction removed successfully")
        );
    }

    @GetMapping()
    public ResponseEntity<ReactionSummaryDTO> getPostReactionSummary(
            @PathVariable Long postId) {

        LOGGER.info("Fetching reaction summary for postId={}", postId);

        ReactionSummaryDTO response = reactionService.getPostReactionSummary(postId);

        return ResponseEntity.ok(response);
    }
}