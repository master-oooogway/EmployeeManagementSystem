package com.ketan.ems_backend.mapper;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.ketan.ems_backend.dto.DepartmentDto;
import com.ketan.ems_backend.dto.DesignationDto;
import com.ketan.ems_backend.dto.EmployeeDto;
import com.ketan.ems_backend.dto.EmployeeStatusDto;
import com.ketan.ems_backend.dto.FamilyMemberDto;
import com.ketan.ems_backend.dto.GenderDto;
import com.ketan.ems_backend.dto.MaritalStatusDto;
import com.ketan.ems_backend.entity.Department;
import com.ketan.ems_backend.entity.Designation;
import com.ketan.ems_backend.entity.Employee;
import com.ketan.ems_backend.entity.EmployeeStatus;
import com.ketan.ems_backend.entity.FamilyMember;
import com.ketan.ems_backend.entity.Gender;
import com.ketan.ems_backend.entity.MaritalStatus;

public class EmployeeMapper {

    // Convert Employee Entity → EmployeeDto
    public static EmployeeDto mapToEmployeeDto(Employee employee) {
        return EmployeeDto.builder()
            .id(employee.getId())
            .firstName(employee.getFirstName())
            .lastName(employee.getLastName())
            .email(employee.getEmail())
            .phone(employee.getPhone())
            .address(employee.getAddress())
            .salary(employee.getSalary())
            .dob(employee.getDob())
            .workLocation(employee.getWorkLocation())
            
            // Relationship IDs (direct casting)
            .departmentId(employee.getDepartment() != null ? employee.getDepartment().getId() : null)
            .designationId(employee.getDesignation() != null ? employee.getDesignation().getId() : null)
            .genderId(employee.getGender() != null ? employee.getGender().getId() : null)
            .maritalStatusId(employee.getMaritalStatus() != null ? employee.getMaritalStatus().getId() : null)
            .statusId(employee.getStatus() != null ? employee.getStatus().getId() : null)
            
            // Nested DTOs
            .department(mapDepartment(employee.getDepartment()))
            .designation(mapDesignation(employee.getDesignation()))
            .gender(mapGender(employee.getGender()))
            .maritalStatus(mapMaritalStatus(employee.getMaritalStatus()))
            .status(mapEmployeeStatus(employee.getStatus()))
            .familyMembers(mapFamilyMembers(employee.getFamilyMembers()))
            .build();
    }

    // Convert EmployeeDto → Employee Entity
    public static Employee mapToEmployee(EmployeeDto employeeDto) {
        return Employee.builder()
            .id(employeeDto.getId())
            .firstName(employeeDto.getFirstName())
            .lastName(employeeDto.getLastName())
            .email(employeeDto.getEmail())
            .phone(employeeDto.getPhone())
            .address(employeeDto.getAddress())
            .salary(employeeDto.getSalary())
            .dob(employeeDto.getDob())
            .workLocation(employeeDto.getWorkLocation())
            .build(); // Relationships set in Service layer
    }

    // ===== HELPER METHODS =====
    private static DepartmentDto mapDepartment(Department department) {
        return department != null ? 
            DepartmentMapper.mapToDepartmentDto(department) : null;
    }

    private static DesignationDto mapDesignation(Designation designation) {
        return designation != null ? 
            DesignationMapper.mapToDesignationDto(designation) : null;
    }

    private static GenderDto mapGender(Gender gender) {
        return gender != null ? 
            GenderMapper.mapToGenderDto(gender) : null;
    }

    private static MaritalStatusDto mapMaritalStatus(MaritalStatus maritalStatus) {
        return maritalStatus != null ? 
            MaritalStatusMapper.mapToMaritalStatusDto(maritalStatus) : null;
    }

    private static EmployeeStatusDto mapEmployeeStatus(EmployeeStatus status) {
        return status != null ? 
            EmployeeStatusMapper.mapToEmployeeStatusDto(status) : null;
    }

    private static List<FamilyMemberDto> mapFamilyMembers(List<FamilyMember> familyMembers) {
         // Replace with this more robust implementation
    if (familyMembers == null || familyMembers.isEmpty()) {
        return Collections.emptyList(); // Return empty list instead of null
    }
    return familyMembers.stream()
            .filter(Objects::nonNull) // Additional null safety
            .map(FamilyMemberMapper::mapToFamilyMemberDto)
            .collect(Collectors.toList());
    }
}