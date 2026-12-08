package com.Seif.Employee.System.AsyncImpl;


import com.Seif.Employee.System.Model.Employee;
import com.Seif.Employee.System.Repository.empRepostitory;
import com.Seif.Employee.System.exceptions.EmployeeNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@AllArgsConstructor
public class AsyncAggregationService {

    private final empRepostitory employeeRepository;


    @Async("taskExecutor")
    public CompletableFuture<Employee> getEmployeeByID(int id) {

        System.out.println(
                "Employee task running on: "
                        + Thread.currentThread().getName()
        );

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(
                        () -> new EmployeeNotFoundException("employee.not.found")
                );

        return CompletableFuture.completedFuture(employee);
    }
}