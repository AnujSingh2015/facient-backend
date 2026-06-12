package com.facient.post.model.entity;


import com.facient.post.utils.enums.ReactionType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "post_reactions",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_post_user",
                        columnNames = {"post_id", "user_id"}
                )
        })
public class PostReaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "post_id")
    private Long postId;

    @Column(name = "user_id")
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "reaction_type")
    private ReactionType reactionType;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
