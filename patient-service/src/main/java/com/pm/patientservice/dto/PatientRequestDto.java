package com.pm.patientservice.dto;

import com.pm.patientservice.dto.validators.CreatePatientValidationGroup;
import com.pm.patientservice.dto.validators.FullUpdatePatientValidationGroup;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientRequestDto {

    @NotBlank(groups = { CreatePatientValidationGroup.class,
            FullUpdatePatientValidationGroup.class }, message = "Name is required")
    @Size(max = 100, message = "Name should not exceed 100 characters")
    private String name;

    @NotBlank(groups = { CreatePatientValidationGroup.class,
            FullUpdatePatientValidationGroup.class }, message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(groups = { CreatePatientValidationGroup.class,
            FullUpdatePatientValidationGroup.class }, message = "Address is required")
    private String address;

    @NotBlank(groups = { CreatePatientValidationGroup.class,
            FullUpdatePatientValidationGroup.class }, message = "Date of birth is required")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Date of birth should be in YYYY-MM-DD format")
    private String dateOfBirth;

    @NotBlank(groups = { CreatePatientValidationGroup.class }, message = "Registered date is required")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Date of birth should be in YYYY-MM-DD format")
    private String registeredDate;
}
