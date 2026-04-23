package com.ketan.ems_backend.service;

import java.util.List;

import com.ketan.ems_backend.dto.FamilyMemberDto;

public interface FamilyMemberService {
    FamilyMemberDto createFamilyMember(FamilyMemberDto dto, Long employeeId);
    List<FamilyMemberDto> getFamilyMembersByEmployeeId(Long employeeId);
}
