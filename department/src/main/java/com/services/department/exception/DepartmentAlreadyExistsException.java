package com.services.department.exception;

public class DepartmentAlreadyExistsException extends RuntimeException  {
    public DepartmentAlreadyExistsException(String message) {
        super(message);
    }
}
