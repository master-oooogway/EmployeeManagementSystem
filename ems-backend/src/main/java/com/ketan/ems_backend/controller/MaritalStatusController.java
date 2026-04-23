package com.ketan.ems_backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ketan.ems_backend.dto.MaritalStatusDto;
import com.ketan.ems_backend.service.MaritalStatusService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/marital-statuses")
@AllArgsConstructor
public class MaritalStatusController {
    
    private final MaritalStatusService maritalStatusService;

    @PostMapping
    public ResponseEntity<MaritalStatusDto> createMaritalStatus(
            @RequestBody MaritalStatusDto maritalStatusDto) {
        MaritalStatusDto savedStatus = maritalStatusService.createMaritalStatus(maritalStatusDto);
        return new ResponseEntity<>(savedStatus, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MaritalStatusDto>> getAllMaritalStatuses() {
        return ResponseEntity.ok(maritalStatusService.getAllMaritalStatuses());
    }
}