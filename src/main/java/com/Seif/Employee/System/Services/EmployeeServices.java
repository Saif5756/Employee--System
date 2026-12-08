package com.Seif.Employee.System.Services;

import com.Seif.Employee.System.Model.Employee;
import com.Seif.Employee.System.Repository.EmployeeRepository;
import com.Seif.Employee.System.exceptions.EmployeeAlreadyExistsException;
import com.Seif.Employee.System.exceptions.EmployeeNotFoundException;
import com.Seif.Employee.System.exceptions.InvalidSortException;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class EmployeeServices {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "firstName", "lastName", "email", "age", "gender", "departmentId", "salary", "createdAt", "updatedAt");
    private final EmployeeRepository employees;

    @Cacheable(value = "employees", key = "#sortBy + '-' + #direction + '-' + #page + '-' + #size + '-' + #departmentId + '-' + #gender")
    public Page<Employee> getAllEmployees(String sortBy, String direction, int page, int size, Long departmentId, String gender) {

        String[] fields = sortBy.split(",");
        List<Sort.Order> orders = new ArrayList<>();

        for (String field : fields) {
            field = field.trim();

            if (!ALLOWED_SORT_FIELDS.contains(field)) {
                throw new InvalidSortException("sorting.invalid.direction");
            }

            orders.add(new Sort.Order(Sort.Direction.fromString(direction), field));
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by(orders));

        if (departmentId == null && gender == null) {
            return employees.findAll(pageable);
        }

        if (departmentId != null && gender == null) {
            return employees.findByDepartmentId(departmentId, pageable);
        }

        if (departmentId != null) {
            return employees.findByDepartmentIdAndGender(departmentId, gender, pageable);
        }

        return employees.findByGender(gender, pageable);
    }

    @Transactional
    @CacheEvict(value = "employees", allEntries = true)
    public Employee addEmployee(Employee employee) {

        if (employees.existsByEmail(employee.getEmail())) {
            throw new EmployeeAlreadyExistsException("Employee Already registered!");
        }

        return employees.save(employee);
    }

    @Transactional
    @Caching(put = {@CachePut(value = "employeeByID", key = "#id")}, evict = {@CacheEvict(value = "employees", allEntries = true)})
    public Employee updateEmployee(int id, Employee employee) {

        Employee employee1 = employees.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        if (employee.getEmail() != null
                && !employee.getEmail().equals(employee1.getEmail())
                && employees.existsByEmail(employee.getEmail())) {
            throw new EmployeeAlreadyExistsException("Employee Already registered!");
        }

        employee1.setFirstName(employee.getFirstName());
        employee1.setLastName(employee.getLastName());
        employee1.setEmail(employee.getEmail());
        employee1.setDepartmentId(employee.getDepartmentId());
        employee1.setSalary(employee.getSalary());
        employee1.setAge(employee.getAge());
        employee1.setGender(employee.getGender());

        return employees.save(employee1);
    }

    @Transactional
    @Caching(evict = {@CacheEvict(value = "employeeByID", key = "#id"), @CacheEvict(value = "employees", allEntries = true)})
    public void deleteEmployee(int id) {
        if (!employees.existsById(id)) {
            throw new EmployeeNotFoundException("Employee not found");
        }
        employees.deleteById(id);
    }

    @Cacheable(value = "employeeByID", key = "#id")
    public Employee getEmployeeByID(int id) {
        return employees.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
    }
}
