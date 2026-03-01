package com.example.microservice_spring_boot_redis_Poc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.microservice_spring_boot_redis_Poc.entity.Employee;;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
    
}
