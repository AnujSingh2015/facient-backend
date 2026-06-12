package com.facient.post.controller;

import com.facient.auth.service.AuthService;
import com.facient.post.model.dto.PostDTO;
import com.facient.post.model.dto.FeedDTO;
import com.facient.post.model.request.PostRequest;
import com.facient.post.service.PostService;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/posts")
@RequiredArgsConstructor
@RestController
public class PostController {

    private static final Logger LOGGER = LoggerFactory.getLogger(PostController.class);

    private final PostService postService;
    private final AuthService authService;

    @PostMapping
    public ResponseEntity<PostDTO> createPost(@RequestBody PostRequest request) {

        Long userId = authService.getCurrentUserId();

        LOGGER.info("Creating post for userId={}, content={}", userId, request.getContent());

        PostDTO createdPost = postService.createPost(userId, request);

        return ResponseEntity.ok(createdPost);
    }

    @GetMapping
    public ResponseEntity<List<PostDTO>> getPosts() {
        LOGGER.info("Fetching all posts");

        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/feed")
    public ResponseEntity<?> getFeed(
            @RequestParam("userId") Long userId,
            Pageable pageable) { // DO NOT put @RequestParam here

        LOGGER.info("Fetching feed for userId={}, page={}, size={}",
                userId, pageable.getPageNumber(), pageable.getPageSize());
        Page<FeedDTO> feed = postService.getFeed(userId, pageable.getPageNumber(), pageable.getPageSize());

        return ResponseEntity.ok(feed);
    }

}
