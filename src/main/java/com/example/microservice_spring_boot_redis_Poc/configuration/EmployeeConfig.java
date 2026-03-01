package com.example.microservice_spring_boot_redis_Poc.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.microservice_spring_boot_redis_Poc.service.EmployeeService;

@Configuration
public class EmployeeConfig {
    @Bean
    public EmployeeService employeeBean(){
        return new EmployeeService();
    }

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
