package com.example.employee_management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee_management.model.Employee;
import com.example.employee_management.Repository.LocalEmployeeRepository;
import com.example.employee_management.Repository.RdsEmployeeRepository;

@Service
public class MigrationService {

    @Autowired
    private LocalEmployeeRepository localRepo;

    @Autowired
    private RdsEmployeeRepository rdsRepo;

    public void migrate() {
        List<Employee> employees = localRepo.findAll();
        rdsRepo.saveAll(employees);
    }
}


