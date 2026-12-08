package com.services.department.services;

import com.services.department.repository.DepartmentRepository;
import com.services.department.entity.Department;
import com.services.department.exception.DepartmentAlreadyExistsException;
import com.services.department.exception.DepartmentNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Transactional
    public Department createDepartment(Department department) {

        if (departmentRepository.existsByName(department.getName())) {
            throw new DepartmentAlreadyExistsException("Department already exists");
        }

        return departmentRepository.save(department);
    }

    public List<Department> getDepartment() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentByID(Long id) {

        return departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id));
    }

    @Transactional
    public void deleteDepartment(Long id) {

        Department department = departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id));

        departmentRepository.delete(department);
    }

    @Transactional
    public Department updateDepartment(Long id, Department department) {

        Department department1 = departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id));

        department1.setName(department.getName());
        department1.setDescription(department.getDescription());

        return departmentRepository.save(department1);
    }
}