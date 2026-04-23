package com.ketan.ems_backend.mapper;

import com.ketan.ems_backend.dto.FamilyMemberDto;
import com.ketan.ems_backend.entity.FamilyMember;

public class FamilyMemberMapper {
    public static FamilyMemberDto mapToFamilyMemberDto(FamilyMember familyMember) {
        return FamilyMemberDto.builder()
            .id(familyMember.getId())
            .name(familyMember.getName())
            .relationship(familyMember.getRelationship())
            .dob(familyMember.getDob())
            .build();
    }

    public static FamilyMember mapToFamilyMember(FamilyMemberDto familyMemberDto) {
        if (familyMemberDto == null) return null;
        return FamilyMember.builder()
            .id(familyMemberDto.getId())
            .name(familyMemberDto.getName())
            .relationship(familyMemberDto.getRelationship())
            .dob(familyMemberDto.getDob())
            .build();
    }
    public static void updateFromDto(FamilyMemberDto dto, FamilyMember entity) {
        if (dto.getName() != null) {
            entity.setName(dto.getName());
        }
        if (dto.getRelationship() != null) {
            entity.setRelationship(dto.getRelationship());
        }
        if (dto.getDob() != null) {
            entity.setDob(dto.getDob());
        }
    }
}