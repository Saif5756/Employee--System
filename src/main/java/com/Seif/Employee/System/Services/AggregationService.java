package com.Seif.Employee.System.Services;

import DTO.AggregationResponse;
import com.Seif.Employee.System.Model.Employee;
import com.Seif.Employee.System.Repository.empRepostitory;
import com.Seif.Employee.System.aggregation.strategy.BasicAggregationStrategy;
import com.Seif.Employee.System.aggregation.strategy.DetailedAggregationStrategy;
import com.Seif.Employee.System.exceptions.EmployeeNotFoundException;
import com.Seif.Employee.System.exceptions.InvalidAggregationTypeException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class AggregationService {
    private final empRepostitory empRepostitory;
    private final BasicAggregationStrategy basicAggregationStrategy;
    private final DetailedAggregationStrategy detailedAggregationStrategy;

    public AggregationResponse getEmployeeByID(Long id, String type) {
        Employee employee = empRepostitory.findById(id).orElseThrow(() -> new EmployeeNotFoundException("employee.not.found"));
        switch (type) {
            case "basic":
                return basicAggregationStrategy.createAggregation(employee);

            case "detailed":
                return detailedAggregationStrategy.createAggregation(employee);

            default:

                throw new InvalidAggregationTypeException("aggregation.invalid.type");


        }
    }
}
