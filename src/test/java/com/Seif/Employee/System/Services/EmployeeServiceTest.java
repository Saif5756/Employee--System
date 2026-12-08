package com.Seif.Employee.System.Services;

import com.Seif.Employee.System.Model.Employee;
import com.Seif.Employee.System.Repository.EmployeeRepository;
import com.Seif.Employee.System.exceptions.EmployeeAlreadyExistsException;
import com.Seif.Employee.System.exceptions.EmployeeNotFoundException;
import com.Seif.Employee.System.exceptions.InvalidSortException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @InjectMocks
    EmployeeServices services;

    @Mock
    EmployeeRepository employees;

    @Test
    void shouldReturnAllEmployeesWhenNoFiltersProvided() {

        Employee employee = new Employee();
        employee.setId(1);
        employee.setFirstName("Seif");

        Page<Employee> expectedEmployees = new PageImpl<>(List.of(employee));

        given(employees.findAll(any(Pageable.class)))
                .willReturn(expectedEmployees);

        Page<Employee> result =
                services.getAllEmployees("id", "asc", 0, 20, null, null);

        assertEquals(expectedEmployees, result);

        then(employees)
                .should()
                .findAll(any(Pageable.class));
    }

    @Test
    void shouldReturnEmployeesByDepartmentWhenDepartmentIdProvided() {

        Long departmentId = 2L;

        Employee employee = new Employee();
        employee.setId(1);
        employee.setDepartmentId(departmentId);

        Page<Employee> expectedEmployees = new PageImpl<>(List.of(employee));

        given(employees.findByDepartmentId(
                eq(departmentId),
                any(Pageable.class)
        )).willReturn(expectedEmployees);

        Page<Employee> result =
                services.getAllEmployees("id", "asc", 0, 20, departmentId, null);

        assertEquals(expectedEmployees, result);

        then(employees)
                .should()
                .findByDepartmentId(
                        eq(departmentId),
                        any(Pageable.class)
                );
    }

    @Test
    void shouldReturnEmployeesByDepartmentAndGenderWhenBothProvided() {

        Long departmentId = 2L;
        String gender = "Male";

        Employee employee = new Employee();
        employee.setId(1);
        employee.setDepartmentId(departmentId);
        employee.setGender(gender);

        Page<Employee> expectedEmployees = new PageImpl<>(List.of(employee));

        given(employees.findByDepartmentIdAndGender(
                eq(departmentId),
                eq(gender),
                any(Pageable.class)
        )).willReturn(expectedEmployees);

        Page<Employee> result =
                services.getAllEmployees(
                        "id",
                        "asc",
                        0,
                        20,
                        departmentId,
                        gender
                );

        assertEquals(expectedEmployees, result);

        then(employees)
                .should()
                .findByDepartmentIdAndGender(
                        eq(departmentId),
                        eq(gender),
                        any(Pageable.class)
                );
    }

    @Test
    void shouldReturnEmployeesByGenderWhenOnlyGenderProvided() {

        String gender = "Male";

        Employee employee = new Employee();
        employee.setId(1);
        employee.setGender(gender);

        Page<Employee> expectedEmployees = new PageImpl<>(List.of(employee));

        given(employees.findByGender(
                eq(gender),
                any(Pageable.class)
        )).willReturn(expectedEmployees);

        Page<Employee> result =
                services.getAllEmployees(
                        "id",
                        "asc",
                        0,
                        20,
                        null,
                        gender
                );

        assertEquals(expectedEmployees, result);

        then(employees)
                .should()
                .findByGender(
                        eq(gender),
                        any(Pageable.class)
                );
    }

    @Test
    void shouldThrowExceptionWhenSortFieldIsInvalid() {

        assertThrows(
                InvalidSortException.class,
                () -> services.getAllEmployees(
                        "invalidField",
                        "asc",
                        0,
                        20,
                        null,
                        null
                )
        );

        then(employees)
                .shouldHaveNoInteractions();
    }

    @Test
    void shouldAddEmployeeWhenEmailDoesNotExist() {

        Employee employee = new Employee();
        employee.setEmail("seif@gmail.com");

        given(employees.existsByEmail(employee.getEmail()))
                .willReturn(false);

        given(employees.save(employee))
                .willReturn(employee);

        Employee result =
                services.addEmployee(employee);

        assertEquals(employee, result);

        then(employees)
                .should()
                .existsByEmail(employee.getEmail());

        then(employees)
                .should()
                .save(employee);
    }

    @Test
    void shouldThrowExceptionWhenEmployeeEmailAlreadyExists() {

        Employee employee = new Employee();
        employee.setEmail("seif@gmail.com");

        given(employees.existsByEmail(employee.getEmail()))
                .willReturn(true);

        assertThrows(
                EmployeeAlreadyExistsException.class,
                () -> services.addEmployee(employee)
        );

        then(employees)
                .should()
                .existsByEmail(employee.getEmail());

        then(employees)
                .should(never())
                .save(employee);
    }

    @Test
    void shouldUpdateEmployeeWhenEmployeeExists() {

        int id = 1;

        Employee existingEmployee = new Employee();
        existingEmployee.setId(id);

        Employee updatedEmployee = new Employee();
        updatedEmployee.setFirstName("Seif");
        updatedEmployee.setLastName("Haitham");
        updatedEmployee.setEmail("seif@gmail.com");
        updatedEmployee.setDepartmentId(2L);
        updatedEmployee.setSalary(15000);
        updatedEmployee.setAge(20);
        updatedEmployee.setGender("Male");

        given(employees.findById(id))
                .willReturn(Optional.of(existingEmployee));

        given(employees.save(existingEmployee))
                .willReturn(existingEmployee);

        Employee result =
                services.updateEmployee(id, updatedEmployee);

        assertEquals("Seif", result.getFirstName());
        assertEquals("Haitham", result.getLastName());
        assertEquals("seif@gmail.com", result.getEmail());
        assertEquals(2L, result.getDepartmentId());
        assertEquals(15000.0, result.getSalary());
        assertEquals(20, result.getAge());
        assertEquals("Male", result.getGender());

        then(employees)
                .should()
                .findById(id);

        then(employees)
                .should()
                .save(existingEmployee);
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingEmployee() {

        int id = 1;

        Employee updatedEmployee = new Employee();

        given(employees.findById(id))
                .willReturn(Optional.empty());

        assertThrows(
                EmployeeNotFoundException.class,
                () -> services.updateEmployee(id, updatedEmployee)
        );

        then(employees)
                .should()
                .findById(id);

        then(employees)
                .should(never())
                .save(any(Employee.class));
    }

    @Test
    void shouldDeleteEmployee() {

        int id = 1;

        given(employees.existsById(id)).willReturn(true);

        services.deleteEmployee(id);

        then(employees)
                .should()
                .deleteById(id);
    }

    @Test
    void shouldReturnEmployeeWhenEmployeeExists() {

        int id = 1;

        Employee employee = new Employee();
        employee.setId(id);
        employee.setFirstName("Seif");

        given(employees.findById(id))
                .willReturn(Optional.of(employee));

        Employee result =
                services.getEmployeeByID(id);

        assertEquals(id, result.getId());
        assertEquals("Seif", result.getFirstName());

        then(employees)
                .should()
                .findById(id);
    }

    @Test
    void shouldThrowExceptionWhenEmployeeDoesNotExist() {

        int id = 1;

        given(employees.findById(id))
                .willReturn(Optional.empty());

        assertThrows(
                EmployeeNotFoundException.class,
                () -> services.getEmployeeByID(id)
        );

        then(employees)

                .should()
                .findById(id);
    }

    @Test
    void shouldThrowExceptionWhenUpdatingToAnExistingEmail() {

        int id = 1;

        Employee existingEmployee = new Employee();
        existingEmployee.setId(id);
        existingEmployee.setEmail("old@example.com");

        Employee updatedEmployee = new Employee();
        updatedEmployee.setEmail("taken@example.com");

        given(employees.findById(id))
                .willReturn(Optional.of(existingEmployee));

        given(employees.existsByEmail("taken@example.com"))
                .willReturn(true);

        assertThrows(
                EmployeeAlreadyExistsException.class,
                () -> services.updateEmployee(id, updatedEmployee)
        );

        then(employees)
                .should(never())
                .save(any(Employee.class));
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistingEmployee() {

        int id = 1;

        given(employees.existsById(id)).willReturn(false);

        assertThrows(
                EmployeeNotFoundException.class,
                () -> services.deleteEmployee(id)
        );

        then(employees)
                .should(never())
                .deleteById(id);
    }
}
