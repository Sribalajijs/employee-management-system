package com.example.employee_management.Config;

import javax.sql.DataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.jdbc.DataSourceBuilder;

@Configuration
public class DataSourceConfig {

    @Bean(name = "rdsDataSource")
    @ConfigurationProperties(prefix = "spring.datasource")
    public DataSource rdsDataSource() {
        return DataSourceBuilder.create().build();
    }
}
