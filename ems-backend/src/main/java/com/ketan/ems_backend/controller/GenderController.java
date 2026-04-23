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

import com.ketan.ems_backend.dto.GenderDto;
import com.ketan.ems_backend.service.GenderService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/genders")
@AllArgsConstructor
public class GenderController {
    
    private final GenderService genderService;

    @PostMapping
    public ResponseEntity<GenderDto> createGender(@RequestBody GenderDto genderDto) {
        GenderDto savedGender = genderService.createGender(genderDto);
        return new ResponseEntity<>(savedGender, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<GenderDto> getGenderById(@PathVariable Long id) {
        GenderDto genderDto = genderService.getGenderById(id);
        return ResponseEntity.ok(genderDto);
    }

    @GetMapping
    public ResponseEntity<List<GenderDto>> getAllGenders() {
        List<GenderDto> genders = genderService.getAllGenders();
        return ResponseEntity.ok(genders);
    }
}