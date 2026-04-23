package com.ketan.ems_backend.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
    // Core Fields (All Scenarios)
    private Long id;  // Auto-populated in responses
    
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50)
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50)
    private String lastName;
    
    @NotBlank @Email
    private String email;
    
    @Pattern(regexp = "^(\\+\\d{1,3}[\\s-]?)?\\d{5,15}$")
    private String phone;
    
    @Size(max = 255)
    private String address;
    
    @PositiveOrZero
    private Double salary;
    
    @NotNull(message = "Date of birth is required")
    private LocalDate dob;
    
    @Size(max = 100)
    private String workLocation;

    // For REQUESTS (POST/PUT) - IDs Only
    private Long departmentId;
    private Long designationId;
    private Long genderId;
    private Long maritalStatusId;
    private Long statusId;

    // For RESPONSES (GET) - Full Nested Objects
    private DepartmentDto department;
    private DesignationDto designation;
    private GenderDto gender;
    private MaritalStatusDto maritalStatus;
    private EmployeeStatusDto status;
    private List<FamilyMemberDto> familyMembers;
}