package com.services.department.services;

import com.services.department.Repositroy.departmentRepostiory;
import com.services.department.entity.Department;
import com.services.department.exception.DepartmentAlreadyExistsException;
import com.services.department.exception.DepartmentNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DepartmentSerivce {

    private final departmentRepostiory departmentrepostiory;

    public Department createDepartment(Department department) {

        if (departmentrepostiory.existsByName(department.getName())) {
            throw new DepartmentAlreadyExistsException("Department already exists");
        }

        return departmentrepostiory.save(department);
    }

    public List<Department> getDepartment() {
        return departmentrepostiory.findAll();
    }

    public Department getDepartmentByID(Long id) {

        return departmentrepostiory.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id));
    }

    public void deleteDepartment(Long id) {

        Department department = departmentrepostiory.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id));

        departmentrepostiory.delete(department);
    }

    public Department updateDepartment(Long id, Department department) {

        Department department1 = departmentrepostiory.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id));

        department1.setName(department.getName());
        department1.setDescription(department.getDescription());

        return departmentrepostiory.save(department1);
    }
}