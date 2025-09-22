package com.example.employee_management.Repository;

import com.example.employee_management.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocalEmployeeRepository extends JpaRepository<Employee, Long> {}

