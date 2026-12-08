package com.Seif.Employee.System.aggregation.strategy;

import DTO.AggregationResponse;
import DTO.DepartmentResponse;
import com.Seif.Employee.System.AsyncImpl.AsyncAggregationService;
import com.Seif.Employee.System.Clients.DepartmentClient;
import com.Seif.Employee.System.Model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component

public class BasicAggregationStrategy implements AggregationStrategy {
    private final AsyncAggregationService aggregationService;
    private final DepartmentClient departmentClient;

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


        return aggregationResponse;
    }
}

