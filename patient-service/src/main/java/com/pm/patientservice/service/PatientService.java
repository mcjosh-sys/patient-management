package com.pm.patientservice.service;

import java.util.List;
import java.util.UUID;

import com.pm.patientservice.dto.PatientRequestDto;
import com.pm.patientservice.dto.PatientResponseDto;

public interface PatientService {


    public List<PatientResponseDto> getPatients();

    public PatientResponseDto getPatientById(UUID id);

    public PatientResponseDto createPatient(PatientRequestDto patientRequestDto);

    public PatientResponseDto updatePatient(UUID id, PatientRequestDto patientRequestDto);

    public PatientResponseDto partialUpdatePatient(UUID id, PatientRequestDto patientRequestDto);

    public void deletePatient(UUID id);

}