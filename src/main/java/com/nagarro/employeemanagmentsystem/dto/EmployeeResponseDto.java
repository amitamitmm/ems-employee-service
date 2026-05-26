package com.nagarro.employeemanagmentsystem.dto;

import com.nagarro.employeemanagmentsystem.enums.Designation;
import com.nagarro.employeemanagmentsystem.enums.EmploymentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String userName;
    private String password;
    private Designation designation;
    private EmploymentType employmentType;
    private List<AddressResponseDto> addresses;
}
