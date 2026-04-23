package com.ketan.ems_backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ketan.ems_backend.dto.DesignationDto;
import com.ketan.ems_backend.entity.Designation;
import com.ketan.ems_backend.exception.ResourceNotFoundException;
import com.ketan.ems_backend.mapper.DesignationMapper;
import com.ketan.ems_backend.repository.DesignationRepository;
import com.ketan.ems_backend.service.DesignationService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DesignationServiceImpl implements DesignationService {

    private final DesignationRepository designationRepository;

    @Override
    public DesignationDto createDesignation(DesignationDto designationDto) {
        Designation designation = DesignationMapper.mapToDesignation(designationDto);
        Designation savedDesignation = designationRepository.save(designation);
        return DesignationMapper.mapToDesignationDto(savedDesignation);
    }

    @Override
    public DesignationDto getDesignationById(Long id) {
        Designation designation = designationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Designation not found with id: " + id));
        return DesignationMapper.mapToDesignationDto(designation);
    }

    @Override
    public List<DesignationDto> getAllDesignations() {
        List<Designation> designations = designationRepository.findAll();
        return designations.stream()
                .map(DesignationMapper::mapToDesignationDto)
                .collect(Collectors.toList());
    }
}