package com.Seif.Employee.System.Annotation;

import com.Seif.Employee.System.Model.Employee;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmployeeAgeValidator
        implements ConstraintValidator<ValidEmployeeAge, Employee> {

    @Override
    public boolean isValid(Employee employee,
                           ConstraintValidatorContext context) {

        if (employee == null) {
            return true;
        }

        // Same age rule for everyone: 18-50, regardless of gender.
        // The previous version allowed females only up to 20, which was a bug.
        int age = employee.getAge();
        return age >= 18 && age <= 50;
    }
}