package com.ketan.ems_backend.service;

import java.util.List;

import com.ketan.ems_backend.dto.GenderDto;

public interface GenderService {
    GenderDto createGender(GenderDto genderDto);
    GenderDto getGenderById(Long id);
    List<GenderDto> getAllGenders();
}
