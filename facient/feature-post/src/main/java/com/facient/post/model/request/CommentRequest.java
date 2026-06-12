package com.facient.post.model.request;

import lombok.Data;


@Data
public class CommentRequest {

    private Long postId;

    private String content;

    private Long parentCommentId;
}
