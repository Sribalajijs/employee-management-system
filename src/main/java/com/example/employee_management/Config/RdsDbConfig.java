package com.example.employee_management.Config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

@Configuration
@Profile("rds")  // This bean will only load when 'rds' profile is active
public class RdsDbConfig {

    @Value("${spring.datasource.url}")
    private String jdbcUrl;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    @Value("${spring.datasource.driver-class-name}")
    private String driverClassName;

    @Bean
    public DataSource rdsDataSource() {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(jdbcUrl);            // RDS JDBC URL
        dataSource.setUsername(username);          // RDS username
        dataSource.setPassword(password);          // RDS password
        dataSource.setDriverClassName(driverClassName); // MySQL driver
        dataSource.setMaximumPoolSize(10);        // Optional, adjust pool size
        dataSource.setMinimumIdle(2);             // Optional
        dataSource.setPoolName("RDS-Hikari-Pool"); // Optional
        return dataSource;
    }
}
