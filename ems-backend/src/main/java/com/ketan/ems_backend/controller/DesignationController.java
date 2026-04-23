package com.ketan.ems_backend.controller;

import com.ketan.ems_backend.dto.DesignationDto;
import com.ketan.ems_backend.service.DesignationService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/designations")
@AllArgsConstructor
public class DesignationController {

    private final DesignationService designationService;

    @PostMapping
    public ResponseEntity<DesignationDto> createDesignation(
            @RequestBody DesignationDto designationDto) {
        DesignationDto savedDesignation = designationService.createDesignation(designationDto);
        return new ResponseEntity<>(savedDesignation, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<DesignationDto> getDesignation(@PathVariable Long id) {
        DesignationDto designationDto = designationService.getDesignationById(id);
        return ResponseEntity.ok(designationDto);
    }

    @GetMapping
    public ResponseEntity<List<DesignationDto>> getAllDesignations() {
        List<DesignationDto> designations = designationService.getAllDesignations();
        return ResponseEntity.ok(designations);
    }
}