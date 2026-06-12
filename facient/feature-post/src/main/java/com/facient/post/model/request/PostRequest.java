package com.facient.post.model.request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
public class PostRequest {

    @NotBlank(message = "Content cannot be empty")
    @Size(max = 500, message = "Content too long")
    private String content;

    private String imageUrl;
}
