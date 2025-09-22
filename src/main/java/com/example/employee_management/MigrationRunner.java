package com.example.employee_management;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.employee_management.Service.MigrationService;

/*@Component
public class MigrationRunner implements CommandLineRunner {

    private final MigrationService migrationService;

    public MigrationRunner(MigrationService migrationService) {
        this.migrationService = migrationService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting migration from Local DB → RDS...");
        migrationService.migrate();
        System.out.println("Migration completed!");
    }
}
*/
@Component
public class MigrationRunner implements CommandLineRunner {

    private final MigrationService migrationService;

    public MigrationRunner(MigrationService migrationService) {
        this.migrationService = migrationService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting migration from Local DB → RDS...");
        migrationService.migrate();
        System.out.println("Migration completed!");
    }
}


