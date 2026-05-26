package com.nagarro.employeemanagmentsystem.service.impl;

import com.nagarro.employeemanagmentsystem.dto.EmployeeRequestDto;
import com.nagarro.employeemanagmentsystem.dto.EmployeeResponseDto;
import com.nagarro.employeemanagmentsystem.entity.Employee;
import com.nagarro.employeemanagmentsystem.exception.EmployeeAlreadyExistException;
import com.nagarro.employeemanagmentsystem.exception.EmployeeNotFoundException;
import com.nagarro.employeemanagmentsystem.mapper.EmployeeMapper;
import com.nagarro.employeemanagmentsystem.repository.EmployeeRepository;
import com.nagarro.employeemanagmentsystem.service.EmployeeService;
import com.nagarro.employeemanagmentsystem.service.kafka.EventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shared.events.EmployeeCreatedEvent;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final EventPublisher eventPublisher;

    @Override
    @Transactional
    public EmployeeResponseDto saveEmployee(EmployeeRequestDto requestDto) {
        if (employeeRepository.existsByEmail(requestDto.getEmail()) || employeeRepository.existsByUserName(requestDto.getUserName())) {
                throw new EmployeeAlreadyExistException("Employee with the same email or username already exists");
        }
        Employee entity = employeeMapper.toEntity(requestDto);
        Employee savedEmployee =  employeeRepository.save(entity);
        eventPublisher.publishEvent(new EmployeeCreatedEvent(
                savedEmployee.getId(),
                savedEmployee.getEmail(),
                savedEmployee.getFirstName()+" "+
                        savedEmployee.getLastName()));
        return employeeMapper.toDto(savedEmployee);
    }

    @Override
    public EmployeeResponseDto getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toDto)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " not found"));

    }

    @Override
    public EmployeeResponseDto updateEmployee(Long id,EmployeeRequestDto request) {

        Employee employee = employeeRepository
                        .findById(id)
                        .orElseThrow(() ->new EmployeeNotFoundException("Employee with id " + id+ " not found"));

        Optional.ofNullable(request.getFirstName())
                .ifPresent(employee::setFirstName);

        Optional.ofNullable(request.getLastName())
                .ifPresent(employee::setLastName);

        Optional.ofNullable(request.getEmail())
                .ifPresent(employee::setEmail);

        Optional.ofNullable(request.getPhoneNumber())
                .ifPresent(employee::setPhoneNumber);

        Optional.ofNullable(request.getPassword())
                .ifPresent(employee::setPassword);

        Optional.ofNullable(request.getDesignation())
                .ifPresent(employee::setDesignation);

        Optional.ofNullable(request.getEmploymentType())
                .ifPresent(employee::setEmploymentType);

        Optional.ofNullable(request.getUserName())
                .ifPresent(userName -> {

                    if (
                            employeeRepository
                                    .existsByUserName(
                                            userName
                                    )
                                    &&
                                    !userName.equals(
                                            employee.getUserName()
                                    )
                    ) {

                        throw new EmployeeAlreadyExistException(
                                "Username already exists"
                        );
                    }

                    employee.setUserName(
                            userName
                    );
                });

        return employeeMapper.toDto(
                employeeRepository.save(
                        employee
                )
        );
    }

    @Override
    public void deleteEmployeeById(Long id) {
            employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " not found"));
            employeeRepository.deleteById(id);
    }

    @Override
    public Page<EmployeeResponseDto> getEmployees(Pageable pageable) {
        return employeeRepository
                .findAll(pageable)
                .map(
                        employeeMapper::toDto
                );
    }

    @Override
    public EmployeeResponseDto getEmployeeByUserName(String userName) {
        return null;
    }

    @Override
    public EmployeeResponseDto getEmployeeByEmail(String email) {
        return null;
    }

    @Override
    public EmployeeResponseDto getEmployeeByPhone(String phoneNumber) {
        return null;
    }
}
