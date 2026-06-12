package com.facient.user.model.dto;

public record UserAddressDTO(Long id,
                             String addressType,
                             String addressLine1,
                             String addressLine2,
                             String city,
                             String state,
                             String country,
                             String pincode) {
}
