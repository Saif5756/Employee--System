package com.services.department.controller;

import com.services.department.entity.Department;
import com.services.department.services.DepartmentService;
import io.micrometer.tracing.annotation.NewSpan;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/departments")
    public Department createDepartment(@Valid @RequestBody Department department) {
        return departmentService.createDepartment(department);
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    @GetMapping("/departments")
    public List<Department> getDepartment() {
        return departmentService.getDepartment();
    }


    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    @GetMapping("/departments/{id}")
    public Department getDepartmentByID(@PathVariable Long id) {
        return departmentService.getDepartmentByID(id);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/departments/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/departments/{id}")
    public Department updatedepartment(@PathVariable Long id, @Valid @RequestBody Department department) {
        return departmentService.updateDepartment(id, department);
    }

}
