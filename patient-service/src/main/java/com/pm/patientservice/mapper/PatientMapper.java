package com.pm.patientservice.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.pm.patientservice.dto.PatientRequestDto;
import com.pm.patientservice.dto.PatientResponseDto;
import com.pm.patientservice.model.PatientModel;

@Component
public class PatientMapper {

    public PatientResponseDto toDto(PatientModel patientModel) {
        return PatientResponseDto.builder()
                .id(patientModel.getId().toString())
                .name(patientModel.getName())
                .email(patientModel.getEmail())
                .dateOfBirth(patientModel.getDateOfBirth().toString())
                .address(patientModel.getAddress())
                .build();
    }

    public PatientModel toModel(PatientRequestDto patientRequestDto) {
        return PatientModel.builder()
                .name(patientRequestDto.getName())
                .email(patientRequestDto.getEmail())
                .dateOfBirth(LocalDate.parse(patientRequestDto.getDateOfBirth()))
                .registeredDate(patientRequestDto.getRegisteredDate() != null
                        ? LocalDate.parse(patientRequestDto.getRegisteredDate())
                        : null)
                .address(patientRequestDto.getAddress())
                .build();
    }
}
