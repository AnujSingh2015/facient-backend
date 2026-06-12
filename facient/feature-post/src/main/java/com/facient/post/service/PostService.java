package com.facient.post.service;

import java.util.List;

import com.facient.post.model.dto.PostDTO;
import com.facient.post.model.dto.FeedDTO;
import com.facient.post.model.entity.Post;
import com.facient.post.model.request.PostRequest;
import com.facient.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class PostService {
    private static final Logger LOGGER = LoggerFactory.getLogger(PostService.class);


    private final PostRepository postRepository;
    private final PostReactionService postReactionService;

    public PostDTO createPost(
            Long userId,
            PostRequest request) {

        Post post = Post.builder()
                .userId(userId)
                .content(request.getContent())
                .imageUrl(request.getImageUrl())
                .likeCount(0)
                .commentCount(0)
                .createdAt(LocalDateTime.now())
                .build();

        Post saved = postRepository.save(post);

        return mapToPostDTO(saved);
    }

    private PostDTO mapToPostDTO(Post post) {
        return new PostDTO(post.getId(),
                post.getUserId(),
                post.getContent(),
                post.getImageUrl(),
                post.getLikeCount(),
                post.getCommentCount(),
                post.getCreatedAt());
    }

    public List<PostDTO> getAllPosts() {

        return postRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToPostDTO)
                .toList();
    }

    private PostDTO mapToResponse(
            Post post) {

        return PostDTO.builder()
                .id(post.getId())
                .userId(post.getUserId())
                .content(post.getContent())
                .imageUrl(post.getImageUrl())
                .likeCount(post.getLikeCount())
                .commentCount(post.getCommentCount())
                .createdAt(post.getCreatedAt())
                .build();
    }

    public Page<FeedDTO> getFeed(Long userId, int page, int size) {
        LOGGER.info("Fetching feed: userId={}, page={}, size={}", userId, page, size);

        Pageable pageable = PageRequest.of(page, size);

        Page<Post> postsPage =
                postRepository.findAllByOrderByCreatedAtDesc(pageable);

        List<Post> posts = postsPage.getContent();

        // If no posts → return empty page early (important optimization)
        if (posts.isEmpty()) {
            LOGGER.info("Post is empty");
            return Page.empty(pageable);
        }

        List<Long> postIds = posts.stream()
                .map(Post::getId)
                .toList();
        LOGGER.info("List of post id: {}",postIds);
        // Reaction aggregation (bulk fetch to avoid N+1)
        Map<Long, Map<String, Integer>> reactionMap =
                postReactionService.getReactionSummary(postIds);

        // User-specific reactions
        Map<Long, String> userReactionMap =
                postReactionService.getUserReactions(userId, postIds);

        List<FeedDTO> dtoList = posts.stream()
                .map(post -> FeedDTO.builder()
                        .id(post.getId())
                        .content(post.getContent())
                        .reactions(
                                reactionMap.getOrDefault(post.getId(), Map.of())
                        )
                        .myReaction(
                                userReactionMap.get(post.getId())
                        )
                        .build()
                )
                .toList();

        return new PageImpl<>(
                dtoList,
                pageable,
                postsPage.getTotalElements()
        );
    }
}
