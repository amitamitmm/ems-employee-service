package com.nagarro.employeemanagmentsystem.controller;

import com.nagarro.employeemanagmentsystem.constant.EmployeeConstant;
import com.nagarro.employeemanagmentsystem.dto.EmployeeRequestDto;
import com.nagarro.employeemanagmentsystem.dto.EmployeeResponseDto;
import com.nagarro.employeemanagmentsystem.entity.Employee;
import com.nagarro.employeemanagmentsystem.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/v1/employees")
@Slf4j
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeResponseDto> saveEmployee(@Valid @RequestBody EmployeeRequestDto employeeRequestDto)
    {
        EmployeeResponseDto response = employeeService.saveEmployee(employeeRequestDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployee(@PathVariable Long id){
        log.info("REST request to get Employee : {}", id);
        EmployeeResponseDto response = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> updateEmployee(@PathVariable Long id, @RequestBody EmployeeRequestDto requestDto) {
        log.debug("REST request to update Employee : {}", id);
        EmployeeResponseDto response = employeeService.updateEmployee(id, requestDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
        log.debug("REST request to delete Employee : {}", id);
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.ok(EmployeeConstant.EMPLOYEE_DELETED_SUCCESS);
    }

    @GetMapping
    public ResponseEntity<Page<EmployeeResponseDto>>getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.debug("REST request to get all Employees");
        Pageable pageable = PageRequest.of(page,size);
        Page<EmployeeResponseDto> employees = employeeService.getEmployees(pageable);
        return ResponseEntity.ok(employees);
    }

}
