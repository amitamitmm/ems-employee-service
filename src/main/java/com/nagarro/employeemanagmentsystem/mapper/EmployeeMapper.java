package com.nagarro.employeemanagmentsystem.mapper;

import com.nagarro.employeemanagmentsystem.dto.*;
import com.nagarro.employeemanagmentsystem.entity.Address;
import com.nagarro.employeemanagmentsystem.entity.Employee;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeeMapper {

    public Employee toEntity(
            EmployeeRequestDto dto
    ) {

        Employee employee =
                Employee.builder()
                        .firstName(
                                dto.getFirstName()
                        )
                        .lastName(
                                dto.getLastName()
                        )
                        .email(
                                dto.getEmail()
                        )
                        .phoneNumber(
                                dto.getPhoneNumber()
                        )
                        .userName(
                                dto.getUserName()
                        )
                        .password(
                                dto.getPassword()
                        )
                        .designation(
                                dto.getDesignation()
                        )
                        .employmentType(
                                dto.getEmploymentType()
                        )
                        .build();

        if (dto.getAddresses() != null) {

            List<Address> addresses =
                    dto.getAddresses()
                            .stream()
                            .map(address ->
                                    toAddressEntity(
                                            address,
                                            employee
                                    ))
                            .toList();

            employee.setAddresses(
                    addresses
            );
        }

        return employee;
    }


    public EmployeeResponseDto toDto(
            Employee employee
    ) {

        return EmployeeResponseDto
                .builder()
                .id(
                        employee.getId()
                )
                .firstName(
                        employee.getFirstName()
                )
                .lastName(
                        employee.getLastName()
                )
                .email(
                        employee.getEmail()
                )
                .phoneNumber(
                        employee.getPhoneNumber()
                )
                .userName(
                        employee.getUserName()
                )
                .password(
                        employee.getPassword()
                )
                .designation(
                        employee.getDesignation()
                )
                .employmentType(
                        employee.getEmploymentType()
                )
                .addresses(

                        employee.getAddresses()
                                == null

                                ? List.of()

                                :

                                employee.getAddresses()
                                        .stream()
                                        .map(
                                                this::toAddressDto
                                        )
                                        .toList()

                )
                .build();
    }


    private Address toAddressEntity(
            AddressRequestDto dto,
            Employee employee
    ) {

        return Address
                .builder()
                .addressLine1(
                        dto.getAddressLine1()
                )
                .addressLine2(
                        dto.getAddressLine2()
                )
                .city(
                        dto.getCity()
                )
                .state(
                        dto.getState()
                )
                .country(
                        dto.getCountry()
                )
                .postalCode(
                        dto.getPostalCode()
                )
                .employee(
                        employee
                )
                .build();
    }


    private AddressResponseDto toAddressDto(
            Address address
    ) {

        return AddressResponseDto
                .builder()
                .id(
                        address.getId()
                )
                .addressLine1(
                        address.getAddressLine1()
                )
                .addressLine2(
                        address.getAddressLine2()
                )
                .city(
                        address.getCity()
                )
                .state(
                        address.getState()
                )
                .country(
                        address.getCountry()
                )
                .postalCode(
                        address.getPostalCode()
                )
                .build();
    }

}