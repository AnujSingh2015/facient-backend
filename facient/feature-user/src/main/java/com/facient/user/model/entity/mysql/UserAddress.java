package com.facient.user.model.entity.mysql;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_addresses")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserAddress {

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
    // Address Details
    // =========================

    @Column(name = "address_type")
    private String addressType;

    @Column(name = "address_line1")
    private String addressLine1;

    @Column(name = "address_line2")
    private String addressLine2;

    private String city;

    private String state;

    private String country;

    private String pincode;
}
