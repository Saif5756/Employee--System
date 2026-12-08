package com.services.department.Repositroy;

import com.services.department.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface departmentRepostiory extends JpaRepository<Department,Long> {
    boolean existsByName(String name);
}
