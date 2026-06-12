package com.facient.user.model.entity.mysql;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "user_experience")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserExperience {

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
    // Company Details
    // =========================

    @Column(name = "company_name")
    private String companyName;

    private String designation;

    @Column(name = "employment_type")
    private String employmentType;

    // =========================
    // Date Details
    // =========================

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "currently_working")
    private Boolean currentlyWorking = false;

    // =========================
    // Description
    // =========================

    @Column(columnDefinition = "TEXT")
    private String description;
}
