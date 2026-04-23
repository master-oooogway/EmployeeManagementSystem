package com.ketan.ems_backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ketan.ems_backend.dto.FamilyMemberDto;
import com.ketan.ems_backend.entity.Employee;
import com.ketan.ems_backend.entity.FamilyMember;
import com.ketan.ems_backend.exception.ResourceNotFoundException;
import com.ketan.ems_backend.mapper.FamilyMemberMapper;
import com.ketan.ems_backend.repository.EmployeeRepository;
import com.ketan.ems_backend.repository.FamilyMemberRepository;
import com.ketan.ems_backend.service.FamilyMemberService;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class FamilyMemberServiceImpl implements FamilyMemberService{
    private final FamilyMemberRepository familyMemberRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public FamilyMemberDto createFamilyMember(FamilyMemberDto dto, Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        
        FamilyMember member = FamilyMemberMapper.mapToFamilyMember(dto);
        member.setEmployee(employee);
        
        return FamilyMemberMapper.mapToFamilyMemberDto(
            familyMemberRepository.save(member)
        );
    }

    @Override
    public List<FamilyMemberDto> getFamilyMembersByEmployeeId(Long employeeId) {
        return familyMemberRepository.findByEmployeeId(employeeId).stream()
                .map(FamilyMemberMapper::mapToFamilyMemberDto)
                .collect(Collectors.toList());
    }
}
