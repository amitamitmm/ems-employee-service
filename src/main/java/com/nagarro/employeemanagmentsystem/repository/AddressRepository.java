package com.nagarro.employeemanagmentsystem.repository;

import com.nagarro.employeemanagmentsystem.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
}
