package com.nagarro.employeemanagmentsystem.repository;

import com.nagarro.employeemanagmentsystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByUserName(String userName);
    boolean existsByEmail(String email);

}
