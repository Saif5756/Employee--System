package com.Seif.Employee.System.Model;

import com.Seif.Employee.System.Annotation.ValidEmployeeAge;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@ValidEmployeeAge
@EntityListeners(AuditingEntityListener.class)
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "{employee.firstName.required}")
    private String firstName;

    @NotBlank(message = "{employee.lastName.required}")
    private String lastName;

    @NotBlank(message = "{employee.email.required}")
    @Email(message = "{employee.email.invalid}")
    private String email;

    @NotBlank(message = "{employee.gender.required}")
    private String gender;

    @Min(value = 18, message = "{employee.age.min}")
    private int age;
    @NotNull(message = "{employee.department.required}")
    private Long departmentId;
    @Min(value = 0, message = "{employee.salary.min}")
    private int salary;
    @CreatedBy
    @Column(name = "created_by", updatable = false)
    private String createdBy;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedBy
    @Column(name = "updated_by")
    private String updatedBy;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
