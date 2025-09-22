package com.example.employee_management;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.ActiveProfiles;

/*@SpringBootTest
class EmployeeManagementApplicationTests {

    @Test
    void contextLoads() {
        // This just checks if Spring context loads
    }
}*/

@SpringBootTest
class EmployeeManagementApplicationTests {
    @Test
    void contextLoads() {
        // Only checks if Spring context loads without trying to connect to default datasource
    }
}

