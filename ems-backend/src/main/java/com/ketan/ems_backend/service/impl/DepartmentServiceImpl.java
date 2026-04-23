package com.ketan.ems_backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ketan.ems_backend.dto.DepartmentDto;
import com.ketan.ems_backend.entity.Department;
import com.ketan.ems_backend.exception.ResourceNotFoundException;
import com.ketan.ems_backend.mapper.DepartmentMapper;
import com.ketan.ems_backend.repository.DepartmentRepository;
import com.ketan.ems_backend.service.DepartmentService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional
    public DepartmentDto createDepartment(DepartmentDto departmentDto) {
        // Validate department name uniqueness
        if (departmentRepository.existsByDepartmentName(departmentDto.getDepartmentName())) {
            throw new IllegalArgumentException("Department name already exists");
        }

        Department department = DepartmentMapper.mapToDepartment(departmentDto);
        Department savedDepartment = departmentRepository.save(department);
        return DepartmentMapper.mapToDepartmentDto(savedDepartment);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentDto getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        return DepartmentMapper.mapToDepartmentDto(department);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentDto> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(DepartmentMapper::mapToDepartmentDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public DepartmentDto updateDepartment(Long id, DepartmentDto departmentDto) {
        Department existingDepartment = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));

        // Check name uniqueness if name changed
        if (!existingDepartment.getDepartmentName().equals(departmentDto.getDepartmentName())) {
            if (departmentRepository.existsByDepartmentName(departmentDto.getDepartmentName())) {
                throw new IllegalArgumentException("Department name already exists");
            }
        }

        existingDepartment.setDepartmentName(departmentDto.getDepartmentName());
        existingDepartment.setDepartmentDescription(departmentDto.getDepartmentDescription());

        Department updatedDepartment = departmentRepository.save(existingDepartment);
        return DepartmentMapper.mapToDepartmentDto(updatedDepartment);
    }

    @Override
    @Transactional
    public void deleteDepartment(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Department not found with id: " + id);
        }

        // Check if department has employees before deletion
        long employeeCount = departmentRepository.countEmployeesInDepartment(id);
        if (employeeCount > 0) {
            throw new IllegalStateException(
                String.format("Cannot delete department with %d employees assigned", employeeCount)
            );
        }

        departmentRepository.deleteById(id);
    }
}