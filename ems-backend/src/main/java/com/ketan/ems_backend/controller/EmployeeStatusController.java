package com.ketan.ems_backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ketan.ems_backend.dto.EmployeeStatusDto;
import com.ketan.ems_backend.service.EmployeeStatusService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/employee-statuses")
@AllArgsConstructor
public class EmployeeStatusController {
    
    private final EmployeeStatusService employeeStatusService;

    @PostMapping
    public ResponseEntity<EmployeeStatusDto> createEmployeeStatus(
            @RequestBody EmployeeStatusDto statusDto) {
        EmployeeStatusDto savedStatus = employeeStatusService.createStatus(statusDto);
        return new ResponseEntity<>(savedStatus, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<EmployeeStatusDto> getEmployeeStatus(@PathVariable Long id) {
        return ResponseEntity.ok(employeeStatusService.getStatusById(id));
    }

    @GetMapping
    public ResponseEntity<List<EmployeeStatusDto>> getAllEmployeeStatuses() {
        List<EmployeeStatusDto> statuses = employeeStatusService.getAllStatuses();
        return ResponseEntity.ok(statuses);
    }
}