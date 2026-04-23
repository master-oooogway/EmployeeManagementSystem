package com.ketan.ems_backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ketan.ems_backend.dto.MaritalStatusDto;
import com.ketan.ems_backend.entity.MaritalStatus;
import com.ketan.ems_backend.mapper.MaritalStatusMapper;
import com.ketan.ems_backend.repository.MaritalStatusRepository;
import com.ketan.ems_backend.service.MaritalStatusService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class MaritalStatusServiceImpl implements MaritalStatusService{
    private final MaritalStatusRepository maritalStatusRepository;

    @Override
    public MaritalStatusDto createMaritalStatus(MaritalStatusDto dto) {
        MaritalStatus status = MaritalStatusMapper.mapToMaritalStatus(dto);
        return MaritalStatusMapper.mapToMaritalStatusDto(maritalStatusRepository.save(status));
    }

    @Override
    public List<MaritalStatusDto> getAllMaritalStatuses() {
        return maritalStatusRepository.findAll().stream()
                .map(MaritalStatusMapper::mapToMaritalStatusDto)
                .collect(Collectors.toList());
    }
}
