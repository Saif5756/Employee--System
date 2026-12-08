package com.Seif.Employee.System.Clients;

import com.Seif.Employee.System.Config.EmployeeFeignConfig;
import com.Seif.Employee.System.Config.KeyclokafeignConfig;
import com.Seif.Employee.System.Model.Employee;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(
        name = "employee-service",
        url = "http://localhost:8080",
        configuration = {EmployeeFeignConfig.class,KeyclokafeignConfig.class}
)
public interface EmployeeClient {

    @GetMapping("/api/employees")
    List<Employee> getEmployees();

    @GetMapping("/api/employees/{id}")
    Employee getEmployeeById(
            @PathVariable("id") Long id
    );

    @PutMapping("/api/employees/{id}")
    Employee UpdateEmployee(
            @PathVariable("id") int id,
            @RequestBody Employee employee
    );
}
