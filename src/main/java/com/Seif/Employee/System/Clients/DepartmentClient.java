package com.Seif.Employee.System.Clients;

import DTO.DepartmentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@FeignClient(
        name = "department-service",
        url = "http://localhost:8585"
)
public interface DepartmentClient {

    @PostMapping("/api/departments")
    DepartmentResponse createDepartment(@RequestBody DepartmentResponse departmentResponse);

    @GetMapping("/api/departments")
    List<DepartmentResponse> getDepartment();

    @GetMapping("/api/departments/{id}")
    DepartmentResponse getDepartmentByID(@PathVariable Long id);

    @PutMapping("/api/departments/{id}")
    DepartmentResponse updateDepartment(
            @PathVariable Long id,
            @RequestBody DepartmentResponse departmentResponse
    );

    @DeleteMapping("/api/departments/{id}")
    void deleteDepartment(@PathVariable Long id);

}