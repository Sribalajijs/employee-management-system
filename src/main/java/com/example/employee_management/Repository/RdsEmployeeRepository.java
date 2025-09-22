package com.example.employee_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.employee_management.model.Employee;

// Repository for AWS RDS database
@Repository
public interface RdsEmployeeRepository extends JpaRepository<Employee, Long> {}


