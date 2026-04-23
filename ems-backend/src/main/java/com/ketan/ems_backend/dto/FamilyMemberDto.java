package com.ketan.ems_backend.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class FamilyMemberDto {
    private Long id;

     @NotBlank(message = "Name is required")
    private String name;
    
    @NotBlank(message = "Relationship is required")
    private String relationship;
    
    @NotNull(message = "Date of birth is required")
    private LocalDate dob;
}