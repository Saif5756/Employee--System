package com.Seif.Employee.System.Annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = EmployeeAgeValidator.class)
public @interface ValidEmployeeAge {

    String message() default "Invalid employee age";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}