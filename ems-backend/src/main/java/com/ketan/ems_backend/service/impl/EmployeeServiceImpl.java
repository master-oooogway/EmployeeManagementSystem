package com.ketan.ems_backend.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ketan.ems_backend.dto.EmployeeDto;
import com.ketan.ems_backend.dto.FamilyMemberDto;
import com.ketan.ems_backend.entity.Department;
import com.ketan.ems_backend.entity.Designation;
import com.ketan.ems_backend.entity.Employee;
import com.ketan.ems_backend.entity.EmployeeStatus;
import com.ketan.ems_backend.entity.FamilyMember;
import com.ketan.ems_backend.entity.Gender;
import com.ketan.ems_backend.entity.MaritalStatus;
import com.ketan.ems_backend.exception.InvalidRequestException;
import com.ketan.ems_backend.exception.ResourceNotFoundException;
import com.ketan.ems_backend.mapper.EmployeeMapper;
import com.ketan.ems_backend.mapper.FamilyMemberMapper;
import com.ketan.ems_backend.repository.DepartmentRepository;
import com.ketan.ems_backend.repository.DesignationRepository;
import com.ketan.ems_backend.repository.EmployeeRepository;
import com.ketan.ems_backend.repository.EmployeeStatusRepository;
import com.ketan.ems_backend.repository.FamilyMemberRepository;
import com.ketan.ems_backend.repository.GenderRepository;
import com.ketan.ems_backend.repository.MaritalStatusRepository;
import com.ketan.ems_backend.service.EmployeeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final DesignationRepository designationRepository;
    private final GenderRepository genderRepository;
    private final MaritalStatusRepository maritalStatusRepository;
    private final EmployeeStatusRepository employeeStatusRepository;
    private final FamilyMemberRepository familyMemberRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        validateRequiredFields(employeeDto);
        
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        resolveAllRelationships(employee, employeeDto);
        
        Employee savedEmployee = employeeRepository.save(employee);
        
        if (employeeDto.getFamilyMembers() != null && !employeeDto.getFamilyMembers().isEmpty()) {
            saveFamilyMembers(employeeDto.getFamilyMembers(), savedEmployee);
        }
        
        log.info("Created employee with ID: {}", savedEmployee.getId());
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));
                
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(EmployeeMapper::mapToEmployeeDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

        // Update basic fields
        updateEmployeeFields(existingEmployee, employeeDto);
        resolveAllRelationships(existingEmployee, employeeDto);
        
        // Handle family members
        if (employeeDto.getFamilyMembers() != null) {
            updateFamilyMembers(existingEmployee, employeeDto.getFamilyMembers());
        } else {
            // Clear family members if null is explicitly passed
            existingEmployee.getFamilyMembers().clear();
        }

        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        log.info("Updated employee with ID: {}", id);
        return EmployeeMapper.mapToEmployeeDto(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));
        
        // Let orphanRemoval handle family members
        employeeRepository.delete(employee);
        log.info("Deleted employee with ID: {}", id);
    }

    @Override
    public List<EmployeeDto> getEmployeesByDepartment(Long departmentId) {
        if (!departmentRepository.existsById(departmentId)) {
            throw new ResourceNotFoundException("Department not found with ID: " + departmentId);
        }
        return employeeRepository.findByDepartmentId(departmentId).stream()
                .map(EmployeeMapper::mapToEmployeeDto)
                .collect(Collectors.toList());
    }

    // ========== PRIVATE HELPER METHODS ==========
    private void validateRequiredFields(EmployeeDto dto) {
        if (dto.getDepartmentId() == null) {
            throw new InvalidRequestException("Department ID is required");
        }
        if (dto.getDesignationId() == null) {
            throw new InvalidRequestException("Designation ID is required");
        }
        if (dto.getGenderId() == null) {
            throw new InvalidRequestException("Gender ID is required");
        }
    }

    private void resolveAllRelationships(Employee employee, EmployeeDto dto) {
        employee.setDepartment(getDepartment(dto.getDepartmentId()));
        employee.setDesignation(getDesignation(dto.getDesignationId()));
        employee.setGender(getGender(dto.getGenderId()));
        employee.setMaritalStatus(getMaritalStatus(dto.getMaritalStatusId()));
        employee.setStatus(getEmployeeStatus(dto.getStatusId()));
    }

    private Department getDepartment(Long id) {
        if (id == null) return null;
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + id));
    }

    private Designation getDesignation(Long id) {
        if (id == null) return null;
        return designationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Designation not found with ID: " + id));
    }

    private Gender getGender(Long id) {
        if (id == null) return null;
        return genderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gender not found with ID: " + id));
    }

    private MaritalStatus getMaritalStatus(Long id) {
        if (id == null) return null;
        return maritalStatusRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MaritalStatus not found with ID: " + id));
    }

    private EmployeeStatus getEmployeeStatus(Long id) {
        if (id == null) return null;
        return employeeStatusRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EmployeeStatus not found with ID: " + id));
    }

    private void updateEmployeeFields(Employee employee, EmployeeDto dto) {
        if (dto.getFirstName() != null) employee.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) employee.setLastName(dto.getLastName());
        if (dto.getEmail() != null) employee.setEmail(dto.getEmail());
        if (dto.getPhone() != null) employee.setPhone(dto.getPhone());
        if (dto.getAddress() != null) employee.setAddress(dto.getAddress());
        if (dto.getSalary() != null) employee.setSalary(dto.getSalary());
        if (dto.getDob() != null) employee.setDob(dto.getDob());
        if (dto.getWorkLocation() != null) employee.setWorkLocation(dto.getWorkLocation());
    }

    private void saveFamilyMembers(List<FamilyMemberDto> familyMemberDtos, Employee employee) {
        if (familyMemberDtos == null || familyMemberDtos.isEmpty()) {
            return;
        }

        List<FamilyMember> members = familyMemberDtos.stream()
            .filter(Objects::nonNull)
            .peek(dto -> validateFamilyMemberDto(dto))
            .map(dto -> {
                FamilyMember member = FamilyMemberMapper.mapToFamilyMember(dto);
                member.setEmployee(employee);
                return member;
            })
            .collect(Collectors.toList());
        
        familyMemberRepository.saveAll(members);
    }

    private void updateFamilyMembers(Employee employee, List<FamilyMemberDto> familyMemberDtos) {
        // Get current members from database
        List<FamilyMember> currentMembers = new ArrayList<>(employee.getFamilyMembers());
        Map<Long, FamilyMember> currentMemberMap = currentMembers.stream()
            .collect(Collectors.toMap(FamilyMember::getId, fm -> fm));

        // Process updates
        List<FamilyMember> updatedMembers = new ArrayList<>();
        
        for (FamilyMemberDto dto : familyMemberDtos) {
            if (dto == null) continue;
            
            validateFamilyMemberDto(dto);
            
            FamilyMember member;
            if (dto.getId() != null && currentMemberMap.containsKey(dto.getId())) {
                // Update existing member
                member = currentMemberMap.get(dto.getId());
                updateMemberFromDto(member, dto);
            } else {
                // Add new member
                member = FamilyMemberMapper.mapToFamilyMember(dto);
                member.setEmployee(employee);
            }
            updatedMembers.add(member);
        }
        
        // Remove members not in the update list
        currentMembers.stream()
            .filter(fm -> !updatedMembers.contains(fm))
            .forEach(fm -> employee.getFamilyMembers().remove(fm));
        
        // Add new members
        updatedMembers.stream()
            .filter(fm -> !currentMembers.contains(fm))
            .forEach(fm -> employee.getFamilyMembers().add(fm));
    }

    private void validateFamilyMemberDto(FamilyMemberDto dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new InvalidRequestException("Name is required for family members");
        }
        if (dto.getRelationship() == null || dto.getRelationship().trim().isEmpty()) {
            throw new InvalidRequestException("Relationship is required for family members");
        }
        if (dto.getDob() == null) {
            throw new InvalidRequestException("Date of birth is required for family members");
        }
    }

    private void updateMemberFromDto(FamilyMember member, FamilyMemberDto dto) {
        member.setName(dto.getName());
        member.setRelationship(dto.getRelationship());
        member.setDob(dto.getDob());
    }
}