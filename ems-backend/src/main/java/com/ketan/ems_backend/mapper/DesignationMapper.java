package com.ketan.ems_backend.mapper;

import com.ketan.ems_backend.dto.DesignationDto;
import com.ketan.ems_backend.entity.Designation;

public class DesignationMapper {
    public static DesignationDto mapToDesignationDto(Designation designation) {
        return DesignationDto.builder()
            .id(designation.getId())
            .title(designation.getTitle())
            .level(designation.getLevel())
            .description(designation.getDescription())
            .build();
    }

    public static Designation mapToDesignation(DesignationDto designationDto) {
        return Designation.builder()
            .id(designationDto.getId())
            .title(designationDto.getTitle())
            .level(designationDto.getLevel())
            .description(designationDto.getDescription())
            .build();
    }
}