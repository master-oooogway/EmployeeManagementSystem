package com.ketan.ems_backend.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    @Size(min = 2, max = 50, message = "First name must be between 2-50 characters")
    private String firstName;

    @Column(name = "last_name", nullable = false)
    @Size(min = 2, max = 50, message = "Last name must be between 2-50 characters")
    private String lastName;

    @Column(name = "email_id", nullable = false, unique = true)
    @Email(message = "Email should be valid")
    private String email;

    @Column(length = 20)
    @Pattern(
        regexp = "^(\\+\\d{1,3}[\\s-]?)?\\d{5,15}$",
        message = "Phone must be 5-15 digits with optional country code"
    )
    private String phone;

    @Column(length = 255)
    @Size(max = 255, message = "Address must be less than 255 characters")
    private String address;

    // Employment Details
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "designation_id")
    private Designation designation;

    @PositiveOrZero(message = "Salary must be positive or zero")
    private Double salary;

    // Personal Information
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gender_id")
    private Gender gender;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dob;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marital_status_id")
    private MaritalStatus maritalStatus;

    // Work Location as simple String
    @Column(name = "work_location", length = 100)
    @Size(max = 100, message = "Work location must be less than 100 characters")
    private String workLocation;

    // Employment Status
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id")
    private EmployeeStatus status;

    // Family Members
    @OneToMany(
        mappedBy = "employee",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    private List<FamilyMember> familyMembers = new ArrayList<>();

    // Helper methods for bidirectional relationship management
    public void addFamilyMember(FamilyMember member) {
        familyMembers.add(member);
        member.setEmployee(this);
    }

    public void removeFamilyMember(FamilyMember member) {
        familyMembers.remove(member);
        member.setEmployee(null);
    }
}