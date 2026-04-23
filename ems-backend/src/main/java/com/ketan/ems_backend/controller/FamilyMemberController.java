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

import com.ketan.ems_backend.dto.FamilyMemberDto;
import com.ketan.ems_backend.service.FamilyMemberService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/family-members")
@AllArgsConstructor
public class FamilyMemberController {
    
    private final FamilyMemberService familyMemberService;

    @PostMapping("/employee/{employeeId}")
    public ResponseEntity<FamilyMemberDto> addFamilyMember(
            @PathVariable Long employeeId,
            @RequestBody FamilyMemberDto familyMemberDto) {
        FamilyMemberDto savedMember = familyMemberService.createFamilyMember(familyMemberDto, employeeId);
        return new ResponseEntity<>(savedMember, HttpStatus.CREATED);
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<FamilyMemberDto>> getFamilyMembersByEmployee(
            @PathVariable Long employeeId) {
        return ResponseEntity.ok(familyMemberService.getFamilyMembersByEmployeeId(employeeId));
    }
}