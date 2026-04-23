package com.ketan.ems_backend.mapper;

import com.ketan.ems_backend.dto.GenderDto;
import com.ketan.ems_backend.entity.Gender;

public class GenderMapper {
    public static GenderDto mapToGenderDto(Gender gender) {
        return GenderDto.builder()
            .id(gender.getId())
            .name(gender.getName())
            .build();
    }

    public static Gender mapToGender(GenderDto genderDto) {
        return Gender.builder()
            .id(genderDto.getId())
            .name(genderDto.getName())
            .build();
    }
}