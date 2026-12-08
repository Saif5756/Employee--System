package com.Seif.Employee.System.Services;

import com.Seif.Employee.System.Clients.EmployeeClient;
import com.Seif.Employee.System.Model.Employee;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class SyncEmployeesService {

    private final EmployeeClient employeeClient;

    public void syncEmployees() {

        try {
            List<Employee> employees = employeeClient.getEmployees();

            log.info("Employees list retrieved successfully. Total employees: {}", employees.size());

            Employee employee = employees.stream()
                    .filter(e -> e.getId() == 5)
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Employee 5 not found"));
            employee.setFirstName("Mahmoud");
            employee.setEmail("mahmoud.ahmed@example.com");
            employee.setAge(30);

            Employee updatedEmployee = employeeClient.UpdateEmployee(5, employee);

            log.info("Employee {} updated successfully. New name: {}", updatedEmployee.getId(), updatedEmployee.getFirstName());

        } catch (Exception e) {
            log.error("Error occurred while syncing employee", e);
        }
    }
}
