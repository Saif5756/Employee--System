package com.Seif.Employee.System.Controller;

import DTO.AggregationResponse;
import com.Seif.Employee.System.Services.AggregationService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AggregationController {
    private final AggregationService aggregationService;

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/api/employee/aggregation/{id}")
    public AggregationResponse getAllEmployee(@PathVariable Long id, @RequestParam String type) {
        return aggregationService.getEmployeeByID(id, type);
    }
}
