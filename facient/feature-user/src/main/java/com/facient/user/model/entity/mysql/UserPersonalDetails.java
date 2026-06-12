package com.facient.user.model.entity.mysql;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "user_personal_details")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class UserPersonalDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserDetails user;

    @Column(name = "full_name")
    private String fullName;

    private LocalDate dob;

    private String gender;

    @Column(name = "marital_status")
    private String maritalStatus;

    private String nationality;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(columnDefinition = "TEXT")
    private String about;

    @Column(name = "profile_img")
    private String profileImageUrl;

    @Column(name = "cover_img")
    private String coverImageUrl;
}
