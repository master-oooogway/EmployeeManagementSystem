package com.ketan.ems_backend.mapper;

import com.ketan.ems_backend.dto.DepartmentDto;
import com.ketan.ems_backend.entity.Department;

public class DepartmentMapper {

    // Convert Department Entity → DepartmentDto
    public static DepartmentDto mapToDepartmentDto(Department department) {
        if (department == null) {
            return null;
        }
        
        return DepartmentDto.builder()
                .id(department.getId())
                .departmentName(department.getDepartmentName())
                .departmentDescription(department.getDepartmentDescription())
                .build();
    }

    // Convert DepartmentDto → Department Entity
    public static Department mapToDepartment(DepartmentDto departmentDto) {
        if (departmentDto == null) {
            return null;
        }

        return Department.builder()
                .id(departmentDto.getId())
                .departmentName(departmentDto.getDepartmentName())
                .departmentDescription(departmentDto.getDepartmentDescription())
                .build();
    }
}