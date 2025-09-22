/*package com.example.employee_management.Controller;

import com.example.employee_management.model.Employee;
import com.example.employee_management.Service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;    

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // POST /employees -> Add employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeeService.addEmployee(employee);
    }

    // GET /employees -> List employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // GET /employees/{id} -> Get single employee
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT /employees/{id} -> Update employee
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        try {
            return ResponseEntity.ok(employeeService.updateEmployee(id, employee));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /employees/{id} -> Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
*/

/*package com.example.employee_management.Controller;

import com.example.employee_management.model.Employee;
import com.example.employee_management.Service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ✅ POST /employees -> Add employee with resume file upload
    @PostMapping
    public ResponseEntity<Employee> addEmployee(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String department,
            @RequestParam Double salary,
            @RequestParam("resume") MultipartFile resumeFile) throws IOException {

        // Upload file to S3 and get the URL
        String resumeUrl = employeeService.uploadFile(resumeFile, name);

        // Create employee object
        Employee employee = new Employee();
        employee.setName(name);
        employee.setEmail(email);
        employee.setDepartment(department);
        employee.setSalary(salary);
        employee.setResumeUrl(resumeUrl);

        // Save employee in DB
        Employee savedEmployee = employeeService.addEmployee(employee);

        return ResponseEntity.ok(savedEmployee);
    }

    // ✅ GET /employees -> List all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // ✅ GET /employees/{id} -> Get single employee
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ PUT /employees/{id} -> Update employee (resume not updated here)
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        try {
            return ResponseEntity.ok(employeeService.updateEmployee(id, employee));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ DELETE /employees/{id} -> Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}*/

package com.example.employee_management.Controller;

import com.example.employee_management.model.Employee;
import com.example.employee_management.Service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/employees")
@CrossOrigin(origins = "*") // Allow cross-origin requests
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ✅ POST /employees -> Add employee with resume file upload
    @PostMapping
    public ResponseEntity<?> addEmployee(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String department,
            @RequestParam Double salary,
            @RequestParam("resume") MultipartFile resumeFile) {

        try {
            if (resumeFile.isEmpty()) {
                return ResponseEntity.badRequest().body("Resume file is empty!");
            }

            // Upload file to S3 and get the URL
            String resumeUrl = employeeService.uploadFile(resumeFile, name);

            // Create employee object
            Employee employee = new Employee();
            employee.setName(name);
            employee.setEmail(email);
            employee.setDepartment(department);
            employee.setSalary(salary);
            employee.setResumeUrl(resumeUrl);

            // Save employee in DB
            Employee savedEmployee = employeeService.addEmployee(employee);

            return ResponseEntity.ok(savedEmployee);

        } catch (IOException e) {
            return ResponseEntity.status(500).body("Error uploading file: " + e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(500).body("Server error: " + e.getMessage());
        }
    }

    // ✅ GET /employees -> List all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // ✅ GET /employees/{id} -> Get single employee
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ PUT /employees/{id} -> Update employee (resume not updated here)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        try {
            Employee updated = employeeService.updateEmployee(id, employee);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ DELETE /employees/{id} -> Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}



