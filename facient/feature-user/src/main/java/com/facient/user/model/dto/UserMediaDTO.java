package com.facient.user.model.dto;

import java.time.LocalDateTime;

public record UserMediaDTO(Long id,

                           String mediaType,

                           String mediaCategory,

                           String fileName,

                           String originalFileName,

                           String fileUrl,

                           String thumbnailUrl,

                           String fileExtension,

                           String mimeType,

                           Long fileSize,

                           String description,

                           String tags,

                           String visibility,

                           Boolean isProfilePicture,

                           Boolean isCoverPicture,

                           Boolean isActive,

                           LocalDateTime uploadedAt,

                           LocalDateTime lastUsedAt) {
}
