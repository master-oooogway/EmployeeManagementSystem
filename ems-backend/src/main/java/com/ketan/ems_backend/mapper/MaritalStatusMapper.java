package com.ketan.ems_backend.mapper;

import com.ketan.ems_backend.dto.MaritalStatusDto;
import com.ketan.ems_backend.entity.MaritalStatus;

public class MaritalStatusMapper {
    public static MaritalStatusDto mapToMaritalStatusDto(MaritalStatus maritalStatus) {
        return MaritalStatusDto.builder()
            .id(maritalStatus.getId())
            .name(maritalStatus.getName())
            .description(maritalStatus.getDescription())
            .build();
    }

    public static MaritalStatus mapToMaritalStatus(MaritalStatusDto maritalStatusDto) {
        return MaritalStatus.builder()
            .id(maritalStatusDto.getId())
            .name(maritalStatusDto.getName())
            .description(maritalStatusDto.getDescription())
            .build();
    }
}