package com.example.microservice_spring_boot_redis_Poc.service;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import org.modelmapper.ModelMapper;

import com.example.microservice_spring_boot_redis_Poc.entity.Employee;
import com.example.microservice_spring_boot_redis_Poc.repository.EmployeeRepo;
import com.example.microservice_spring_boot_redis_Poc.response.EmployeeResponse;

public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private ModelMapper mapper;

    public EmployeeResponse getEmployeeById(int id){
        Optional<Employee> employee = employeeRepo.findById(id);
        EmployeeResponse response = mapper.map(employee, EmployeeResponse.class);
        return response;
    }
}
