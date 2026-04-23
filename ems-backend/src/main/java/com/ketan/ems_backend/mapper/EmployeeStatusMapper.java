package com.ketan.ems_backend.mapper;

import com.ketan.ems_backend.dto.EmployeeStatusDto;
import com.ketan.ems_backend.entity.EmployeeStatus;

public class EmployeeStatusMapper {
    public static EmployeeStatusDto mapToEmployeeStatusDto(EmployeeStatus status) {
        return EmployeeStatusDto.builder()
            .id(status.getId())
            .name(status.getName())
            .description(status.getDescription())
            .build();
    }

    public static EmployeeStatus mapToEmployeeStatus(EmployeeStatusDto statusDto) {
        return EmployeeStatus.builder()
            .id(statusDto.getId())
            .name(statusDto.getName())
            .description(statusDto.getDescription())
            .build();
    }
}