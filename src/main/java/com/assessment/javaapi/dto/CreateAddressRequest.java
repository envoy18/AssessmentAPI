package com.assessment.javaapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateAddressRequest(
        @NotNull Long userId,
        @NotBlank String addressLine1,
        String addressLine2,
        @NotBlank String zipCode
) {
}
