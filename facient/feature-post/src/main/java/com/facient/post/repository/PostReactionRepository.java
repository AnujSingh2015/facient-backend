package com.facient.post.repository;

import com.facient.post.model.entity.PostReaction;
import com.facient.post.utils.enums.ReactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PostReactionRepository extends JpaRepository<PostReaction, Long> {

    Optional<PostReaction> findByPostIdAndUserId(
            Long postId,
            Long userId);

    void deleteByPostIdAndUserId(
            Long postId,
            Long userId);

    List<PostReaction> findByPostId(
            Long postId);

    long countByPostIdAndReactionType(
            Long postId,
            ReactionType reactionType);
    @Query("""
       SELECT r.reactionType,
              COUNT(r)
       FROM PostReaction r
       WHERE r.postId = :postId
       GROUP BY r.reactionType
       """)
    List<Object[]> getReactionSummary(@Param("postId") Long postId);

    @Query("""
    SELECT pr.postId, pr.reactionType, COUNT(pr)
    FROM PostReaction pr
    WHERE pr.postId IN :postIds
    GROUP BY pr.postId, pr.reactionType
""")
    List<Object[]> fetchReactionSummary(@Param("postIds") List<Long> postIds);

    @Query("""
    SELECT pr.postId, pr.reactionType
    FROM PostReaction pr
    WHERE pr.userId = :userId
      AND pr.postId IN :postIds
""")
    List<Object[]> fetchUserReactions(
            @Param("userId") Long userId,
            @Param("postIds") List<Long> postIds
    );

}
