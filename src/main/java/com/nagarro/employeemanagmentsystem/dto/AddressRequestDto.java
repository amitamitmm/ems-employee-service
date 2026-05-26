package com.nagarro.employeemanagmentsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressRequestDto {

    @NotBlank(message = "Address Line 1 is required")
    @Size(max = 150, message = "Address Line 1 cannot exceed 150 characters")
    private String addressLine1;

    @Size(max = 150, message = "Address Line 2 cannot exceed 150 characters")
    private String addressLine2;

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 50, message = "City must be between 2 and 50 characters")
    private String city;

    @NotBlank(message = "State is required")
    @Size(min = 2, max = 50, message = "State must be between 2 and 50 characters")
    private String state;

    @NotBlank(message = "Country is required")
    @Size(min = 2, max = 50, message = "Country must be between 2 and 50 characters")
    private String country;

    @NotBlank(message = "Postal code is required")
    @Pattern(
            regexp = "^[0-9]{6}$",
            message = "Postal code must be a valid 6 digit code"
    )
    private String postalCode;
}