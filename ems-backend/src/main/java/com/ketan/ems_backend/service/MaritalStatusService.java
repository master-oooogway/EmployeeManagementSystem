package com.ketan.ems_backend.service;

import java.util.List;

import com.ketan.ems_backend.dto.MaritalStatusDto;

public interface MaritalStatusService {
    MaritalStatusDto createMaritalStatus(MaritalStatusDto dto);
    List<MaritalStatusDto> getAllMaritalStatuses();
}
