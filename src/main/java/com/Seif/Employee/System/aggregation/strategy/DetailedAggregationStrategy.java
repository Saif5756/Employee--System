package com.Seif.Employee.System.aggregation.strategy;

import DTO.AggregationResponse;
import DTO.DepartmentResponse;
import com.Seif.Employee.System.AsyncImpl.AsyncAggregationService;
import com.Seif.Employee.System.Clients.DepartmentClient;
import com.Seif.Employee.System.Model.Employee;
import com.Seif.Employee.System.Repository.empRepostitory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@AllArgsConstructor
@Component
public class DetailedAggregationStrategy implements AggregationStrategy {
    private final AsyncAggregationService aggregationService;
    private final DepartmentClient departmentClient;
    private final empRepostitory empRepository;

    @Override
    public AggregationResponse createAggregation(Employee employee) {
        DepartmentResponse departmentResponse = departmentClient.getDepartmentByID(employee.getDepartmentId());

        AggregationResponse aggregationResponse = new AggregationResponse();
        aggregationResponse.setId(employee.getId());
        aggregationResponse.setFirstName(employee.getFirstName());
        aggregationResponse.setLastName(employee.getLastName());
        aggregationResponse.setEmail(employee.getEmail());
        aggregationResponse.setGender(employee.getGender());
        aggregationResponse.setAge(employee.getAge());
        aggregationResponse.setSalary(employee.getSalary());
        aggregationResponse.setDepartment(departmentResponse);

        if (employee.getSalary() >= 10000) {
            aggregationResponse.setSalaryLevel("High");
        } else {
            aggregationResponse.setSalaryLevel("Low");
        }
        aggregationResponse.setEmployeeCount(empRepository.countByDepartmentId(employee.getDepartmentId()));

        return aggregationResponse;

    }
}
