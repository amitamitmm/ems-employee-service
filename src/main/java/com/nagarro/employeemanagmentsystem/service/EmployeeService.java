package com.nagarro.employeemanagmentsystem.service;

import com.nagarro.employeemanagmentsystem.dto.EmployeeRequestDto;
import com.nagarro.employeemanagmentsystem.dto.EmployeeResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nagarro.employeemanagmentsystem.entity.Employee;

public interface EmployeeService {

    EmployeeResponseDto saveEmployee(EmployeeRequestDto requestDto);

    EmployeeResponseDto getEmployeeById(Long id);

    EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto requestDto);

    void deleteEmployeeById(Long id);

    Page<EmployeeResponseDto> getEmployees(Pageable pageable);

    EmployeeResponseDto getEmployeeByUserName(String userName);

    EmployeeResponseDto getEmployeeByEmail(String email);

    EmployeeResponseDto getEmployeeByPhone(String phoneNumber);


}
