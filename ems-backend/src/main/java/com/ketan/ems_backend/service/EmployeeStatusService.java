package com.ketan.ems_backend.service;

import java.util.List;

import com.ketan.ems_backend.dto.EmployeeStatusDto;

public interface EmployeeStatusService {
    EmployeeStatusDto createStatus(EmployeeStatusDto dto);
    EmployeeStatusDto getStatusById(Long id);
    List<EmployeeStatusDto> getAllStatuses();
}
