package com.Seif.Employee.System.Scheduled;

import com.Seif.Employee.System.Services.SyncEmployeesService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@AllArgsConstructor
public class SyncEmployeesScheduler {

    private final SyncEmployeesService syncEmployeesService;

    @Scheduled(fixedRateString = "${employee.job.fixed-rate}", initialDelayString = "${employee.job.initial-delay}")
    public void syncEmployee() {
        syncEmployeesService.syncEmployees();
    }
}
