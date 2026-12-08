package com.Seif.Employee.System.Controller;

import com.Seif.Employee.System.Annotation.ValidEmployeeAge;
import com.Seif.Employee.System.Model.Employee;
import com.Seif.Employee.System.Services.EmployeeServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api")
@ValidEmployeeAge
@AllArgsConstructor
public class EmployeeController {

    private final EmployeeServices employeeService;

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/employees")
    public Page<Employee> getAllEmployee(@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String direction, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size, @RequestParam(name = "departmentid", required = false) Long departmentid, @RequestParam(name = "gender", required = false) String gender) {
        return employeeService.getAllEmployees(sortBy, direction, page, size, departmentid, gender);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/employees/{id}")
    public Employee getEmployeeByID(@PathVariable int id) {
        return employeeService.getEmployeeByID(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/employees")
    public Employee addemp(@Valid @RequestBody Employee employee) {
        return employeeService.addEmployee(employee);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/employees/{id}")
    public Employee updateEmployee(@PathVariable int id, @Valid @RequestBody Employee employee) {
        return employeeService.updateEmployee(id, employee);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/employees/{id}")
    public void deleteemp(@PathVariable int id) {
        employeeService.deleteEmployee(id);
    }

}
