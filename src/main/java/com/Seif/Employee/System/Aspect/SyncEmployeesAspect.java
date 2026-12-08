package com.Seif.Employee.System.Aspect;

import com.Seif.Employee.System.Properties.EmployeeJobProperties;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
@AllArgsConstructor
public class SyncEmployeesAspect {

    private final EmployeeJobProperties employeeJobProperties;

    @Around("execution(* com.Seif.Employee.System.Scheduled.SyncEmployeesScheduler.syncEmployee())")
    public Object logSyncEmployee(ProceedingJoinPoint joinPoint) throws Throwable {

        log.info("Employee synchronization job started");

        log.info("Fixed_Rate={}", employeeJobProperties.getFixedRate());

        try {

            return joinPoint.proceed();

        } finally {

             log.info("Employee synchronization job finished");
        }
    }
}