package com.nagarro.employeemanagmentsystem.dto;

import com.nagarro.employeemanagmentsystem.enums.Designation;
import com.nagarro.employeemanagmentsystem.enums.EmploymentType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeRequestDto {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Phone number must be valid"
    )
    private String phoneNumber;

    @NotBlank(message = "Username is required")
    @Size(min = 4, max = 20)
    private String userName;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 20)
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=]).*$",
            message = "Password must contain uppercase, lowercase, number and special character"
    )
    private String password;

    @NotNull(message = "Designation is required")
    private Designation designation;

    @NotNull(message = "Employment type is required")
    private EmploymentType employmentType;

    @NotEmpty(message = "At least one address is required")
    @Valid
    private List<AddressRequestDto> addresses;

}