package com.ketan.ems_backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ketan.ems_backend.dto.EmployeeStatusDto;
import com.ketan.ems_backend.entity.EmployeeStatus;
import com.ketan.ems_backend.exception.ResourceNotFoundException;
import com.ketan.ems_backend.mapper.EmployeeStatusMapper;
import com.ketan.ems_backend.repository.EmployeeStatusRepository;
import com.ketan.ems_backend.service.EmployeeStatusService;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class EmployeeStatusServiceImpl implements  EmployeeStatusService{
    private final EmployeeStatusRepository repository;

    @Override
    public EmployeeStatusDto createStatus(EmployeeStatusDto dto) {
        EmployeeStatus status = EmployeeStatusMapper.mapToEmployeeStatus(dto);
        return EmployeeStatusMapper.mapToEmployeeStatusDto(repository.save(status));
    }

    @Override
    public EmployeeStatusDto getStatusById(Long id) {
        return repository.findById(id)
                .map(EmployeeStatusMapper::mapToEmployeeStatusDto)
                .orElseThrow(() -> new ResourceNotFoundException("Status not found"));
    }

    @Override
    public List<EmployeeStatusDto> getAllStatuses() {
        return repository.findAll()
            .stream()
            .map(status -> new EmployeeStatusDto(
                    status.getId(),
                    status.getName(),
                    status.getDescription()))
            .collect(Collectors.toList());
    }
    
}
