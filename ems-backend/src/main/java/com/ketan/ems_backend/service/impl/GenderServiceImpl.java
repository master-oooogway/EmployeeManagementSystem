package com.ketan.ems_backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ketan.ems_backend.dto.GenderDto;
import com.ketan.ems_backend.entity.Gender;
import com.ketan.ems_backend.exception.ResourceNotFoundException;
import com.ketan.ems_backend.mapper.GenderMapper;
import com.ketan.ems_backend.repository.GenderRepository;
import com.ketan.ems_backend.service.GenderService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class GenderServiceImpl implements GenderService {

    private final GenderRepository genderRepository;
    @Override
    public GenderDto createGender(GenderDto genderDto) {
        Gender gender = GenderMapper.mapToGender(genderDto);
        Gender savedGender = genderRepository.save(gender);
        return GenderMapper.mapToGenderDto(savedGender);
    }

    @Override
    public GenderDto getGenderById(Long id) {
        Gender gender = genderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gender not found"));
        return GenderMapper.mapToGenderDto(gender);
    }

    @Override
    public List<GenderDto> getAllGenders() {
        return genderRepository.findAll().stream()
                .map(GenderMapper::mapToGenderDto)
                .collect(Collectors.toList());
    }
    
}
