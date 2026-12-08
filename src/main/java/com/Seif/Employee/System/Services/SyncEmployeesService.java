package com.Seif.Employee.System.Services;

import com.Seif.Employee.System.Model.Employee;
import com.Seif.Employee.System.Repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class SyncEmployeesService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeServices employeeServices;

    public void syncEmployees() {

        try {
            // Local sync: read every employee from our own repository and
            // re-save it through the local service (which also refreshes
            // the caches). Previously this called our own REST API over
            // Feign (a self-call to http://localhost:8080) and only ever
            // touched the hard-coded employee with id 5, overwriting it
            // with demo data ("Mahmoud"). That id and that demo mutation
            // are removed: there is no external source system to sync
            // from, so the job is now a reconciliation pass over all
            // employees. If a real external source is added later, the
            // fetch should come from that source, not from ourselves.
            List<Employee> employees = employeeRepository.findAll();

            log.info("Employees list retrieved successfully. Total employees: {}", employees.size());

            for (Employee employee : employees) {
                Employee updatedEmployee = employeeServices.updateEmployee(employee.getId(), employee);
                log.info("Employee {} synced successfully.", updatedEmployee.getId());
            }

        } catch (Exception e) {
            log.error("Error occurred while syncing employees", e);
        }
    }
}
