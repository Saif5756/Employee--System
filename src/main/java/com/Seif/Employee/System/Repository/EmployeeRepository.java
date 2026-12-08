package com.Seif.Employee.System.Repository;

import com.Seif.Employee.System.Annotation.ValidEmployeeAge;
import com.Seif.Employee.System.Model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@ValidEmployeeAge
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);

    Page<Employee> findByDepartmentId(Long departmentId, Pageable pageable);

    Page<Employee> findByDepartmentIdAndGender(
            Long departmentId,
            String gender,
            Pageable pageable
    );

    Page<Employee> findByGender(String gender, Pageable pageable);

    Optional<Employee> findById(Long id);

    Long countByDepartmentId(Long departmentId);
}
