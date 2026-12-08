package com.Seif.Employee.System.Services;

import com.Seif.Employee.System.Model.Employee;
import com.Seif.Employee.System.Repository.empRepostitory;
import com.Seif.Employee.System.exceptions.EmployeeAlreadyExistsException;
import com.Seif.Employee.System.exceptions.EmployeeNotFoundException;
import com.Seif.Employee.System.exceptions.InvalidSortException;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class EmployeeServices {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "firstName", "lastName", "email", "age", "gender", "departmentId", "salary", "createdAt", "updatedAt");
    private final empRepostitory employees;

    @Cacheable(value = "employees", key = "#sortBy + '-' + #direction + '-' + #departmentId + '-' + #gender")
    public List<Employee> getAllEmployees(String sortBy, String direction, Long departmentId, String gender) {

        String[] fields = sortBy.split(",");
        List<Sort.Order> orders = new ArrayList<>();

        for (String field : fields) {
            field = field.trim();

            if (!ALLOWED_SORT_FIELDS.contains(field)) {
                throw new InvalidSortException("sorting.invalid.direction");
            }

            orders.add(new Sort.Order(Sort.Direction.fromString(direction), field));
        }

        Sort sort = Sort.by(orders);

        if (departmentId == null && gender == null) {
            return employees.findAll(sort);
        }

        if (departmentId != null && gender == null) {
            return employees.findByDepartmentId(departmentId, sort);
        }

        if (departmentId != null) {
            return employees.findByDepartmentIdAndGender(departmentId, gender, sort);
        }

        return employees.findByGender(gender, sort);
    }

    @CacheEvict(value = "employees", allEntries = true)
    public Employee addEmployee(Employee employee) {

        if (employees.existsByEmail(employee.getEmail())) {
            throw new EmployeeAlreadyExistsException("Employee Already registered!");
        }

        return employees.save(employee);
    }

    @Caching(put = {@CachePut(value = "employeeByID", key = "#id")}, evict = {@CacheEvict(value = "employees", allEntries = true)})
    public Employee updateEmployee(int id, Employee employee) {

        Employee employee1 = employees.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        employee1.setFirstName(employee.getFirstName());
        employee1.setLastName(employee.getLastName());
        employee1.setEmail(employee.getEmail());
        employee1.setDepartmentId(employee.getDepartmentId());
        employee1.setSalary(employee.getSalary());
        employee1.setAge(employee.getAge());
        employee1.setGender(employee.getGender());

        return employees.save(employee1);
    }

    @Caching(evict = {@CacheEvict(value = "employeeByID", key = "#id"), @CacheEvict(value = "employees", allEntries = true)})
    public void deleteEmployee(int id) {
        employees.deleteById(id);
    }

    @Cacheable(value = "employeeByID", key = "#id")
    public Employee getEmployeeByID(int id) {
        return employees.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
    }
}