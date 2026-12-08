package com.Seif.Employee.System.Repository;

import com.Seif.Employee.System.Annotation.ValidEmployeeAge;
import com.Seif.Employee.System.Model.Employee;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@ValidEmployeeAge
public interface empRepostitory extends JpaRepository<Employee, Integer> {

    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Employee> findByDepartmentId(Long departmentId, Sort sort);

    List<Employee> findByDepartmentIdAndGender(
            Long departmentId,
            String gender,
            Sort sort
    );

    List<Employee> findByGender(String gender, Sort sort);

    Optional<Employee> findById(Long id);

    Long countByDepartmentId(Long departmentId);
}