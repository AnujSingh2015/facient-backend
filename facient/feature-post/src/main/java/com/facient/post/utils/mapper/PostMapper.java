package com.facient.post.utils.mapper;

import com.facient.post.model.dto.CommentDTO;
import com.facient.post.model.entity.Comment;

public class PostMapper {public static CommentDTO toDto(Comment comment) {
    return CommentDTO.builder()
            .id(comment.getId())
            .postId(comment.getPost().getId())
            .userId(comment.getUser().getId())
            .commentText(comment.getCommentText())
            .createdAt(comment.getCreatedAt())
            .build();
}
}