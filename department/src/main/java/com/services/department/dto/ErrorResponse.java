package com.services.department.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class ErrorResponse {

    private String message;

    private int status;

    private LocalDateTime localDateTime;

    private Map<String, String> errors;

}
