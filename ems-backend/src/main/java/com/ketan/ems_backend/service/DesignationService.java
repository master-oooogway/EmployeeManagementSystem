package com.ketan.ems_backend.service;

import java.util.List;

import com.ketan.ems_backend.dto.DesignationDto;

public interface DesignationService {
    DesignationDto createDesignation(DesignationDto designationDto);
    DesignationDto getDesignationById(Long id);
    List<DesignationDto> getAllDesignations();
}