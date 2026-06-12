package com.facient.user.model.entity.mysql;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_education")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserEducation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // User Mapping
    // =========================

    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private UserDetails user;

    // =========================
    // Education Details
    // =========================

    private String degree;

    private String specialization;

    @Column(name = "college_name")
    private String collegeName;

    @Column(name = "university_name")
    private String universityName;

    @Column(name = "start_year")
    private Integer startYear;

    @Column(name = "end_year")
    private Integer endYear;

    private Double percentage;
}
