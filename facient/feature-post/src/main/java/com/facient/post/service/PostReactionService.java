package com.facient.post.service;

import com.facient.auth.service.AuthService;
import com.facient.post.model.dto.ReactionSummaryDTO;
import com.facient.post.model.entity.PostReaction;
import com.facient.post.model.request.ReactionRequest;
import com.facient.post.repository.PostReactionRepository;
import com.facient.post.repository.PostRepository;
import com.facient.post.utils.enums.ReactionType;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.*;


@RequiredArgsConstructor
@Transactional
@Service
public class PostReactionService {

    private static final Logger LOGGER = LoggerFactory.getLogger(PostReactionService.class);

    private final PostReactionRepository reactionRepository;
    private final AuthService authService;
    private final PostRepository postRepository;

    public void reactToPost(
            Long postId,
            ReactionRequest request) {
        LOGGER.info("React to the post: {}",postId);

        Long userId = authService.getCurrentUserId();

        Optional<PostReaction> existing =
                reactionRepository.findByPostIdAndUserId(
                        postId,
                        userId);

        if (existing.isPresent()) {

            PostReaction reaction = existing.get();

            reaction.setReactionType(
                    request.reactionType());

            reactionRepository.save(reaction);

            return;
        }

        PostReaction reaction =
                PostReaction.builder()
                        .postId(postId)
                        .userId(userId)
                        .reactionType(
                                request.reactionType())
                        .createdAt(LocalDateTime.now())
                        .build();

        reactionRepository.save(reaction);
        postRepository.incrementLikeCount(postId);
    }

    public void removeReaction(Long postId) {

        Long userId = authService.getCurrentUserId();

        reactionRepository.deleteByPostIdAndUserId(
                postId,
                userId);
    }

    public ReactionSummaryDTO getPostReactionSummary(
            Long postId) {

        List<Object[]> results =
                reactionRepository.getReactionSummary(postId);
        ReactionType userReaction =
                reactionRepository
                        .findByPostIdAndUserId(postId, authService.getCurrentUserId())
                        .map(PostReaction::getReactionType)
                        .orElse(null);

        Map<ReactionType, Long> summary =
                new EnumMap<>(ReactionType.class);

        for (Object[] row : results) {

            ReactionType reactionType =
                    (ReactionType) row[0];

            Long count =
                    ((Number) row[1]).longValue();

            summary.put(reactionType, count);
        }

        return new ReactionSummaryDTO(summary,userReaction);
    }

    public Map<Long, Map<String, Integer>> getReactionSummary(List<Long> postIds) {

        if (postIds == null || postIds.isEmpty()) {
            return Map.of();
        }

        List<Object[]> rows =
                reactionRepository.fetchReactionSummary(postIds);

        Map<Long, Map<String, Integer>> result = new HashMap<>();

        for (Object[] row : rows) {

            Long postId = ((Number) row[0]).longValue();
            String type = ((ReactionType) row[1]).name();
            Integer count = ((Number) row[2]).intValue();

            result
                    .computeIfAbsent(postId, k -> new HashMap<>())
                    .put(type, count);
        }

        return result;
    }

    public Map<Long, String> getUserReactions(Long userId, List<Long> postIds) {

        if (userId == null || postIds == null || postIds.isEmpty()) {
            return Map.of();
        }

        List<Object[]> rows =
                reactionRepository.fetchUserReactions(userId, postIds);

        Map<Long, String> result = new HashMap<>();

        for (Object[] row : rows) {

            Long postId = ((Number) row[0]).longValue();
            String reaction = ((ReactionType) row[1]).name();

            result.put(postId, reaction);
        }

        return result;
    }
}