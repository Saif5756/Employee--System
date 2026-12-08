package com.Seif.Employee.System.aggregation.strategy;

import DTO.AggregationResponse;
import com.Seif.Employee.System.Model.Employee;

public interface AggregationStrategy {
    AggregationResponse createAggregation(Employee employee);
}
