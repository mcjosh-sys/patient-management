package com.pm.patientservice.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import billing.BillingResponse;

import com.pm.patientservice.grpc.BillingServiceGrpcClient;

import org.springframework.stereotype.Service;

import com.pm.patientservice.dto.PatientRequestDto;
import com.pm.patientservice.dto.PatientResponseDto;
import com.pm.patientservice.exception.EmailAlreadyExistsException;
import com.pm.patientservice.exception.PatientNotFoundException;
import com.pm.patientservice.mapper.Mapper;
import com.pm.patientservice.model.PatientModel;
import com.pm.patientservice.repository.PatientRepository;
import com.pm.patientservice.service.PatientService;

import lombok.extern.java.Log;

@Service
@Log
public class PatientServiceImpl implements PatientService {

        private final PatientRepository patientRepository;
        private final BillingServiceGrpcClient billingServiceGrpcClient;
        private final Mapper<PatientModel, PatientResponseDto, PatientRequestDto> patientMapper;

        public PatientServiceImpl(PatientRepository patientRepository, BillingServiceGrpcClient billingServiceGrpcClient,
                                  Mapper<PatientModel, PatientResponseDto, PatientRequestDto> patientMapper) {
                this.patientRepository = patientRepository;
            this.billingServiceGrpcClient = billingServiceGrpcClient;
            this.patientMapper = patientMapper;
        }

        @Override
        public List<PatientResponseDto> getPatients() {
                List<PatientModel> patients = patientRepository.findAll();
                return patients.stream()
                                .map(patientMapper::toResponseDto)
                                .toList();
        }

        @Override
        public PatientResponseDto getPatientById(UUID id) {
                return patientRepository.findById(id)
                                .map(patientMapper::toResponseDto)
                                .orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: ", id));
        }

        @Override
        public PatientResponseDto createPatient(PatientRequestDto patientRequestDto) {
                if (patientRepository.existsByEmail(patientRequestDto.getEmail())) {
                        throw new EmailAlreadyExistsException("A patient with this email already exists",
                                        patientRequestDto.getEmail());
                }
                PatientModel patient = patientMapper.toModel(patientRequestDto);
                PatientModel savedPatient = patientRepository.save(patient);
                BillingResponse response = billingServiceGrpcClient.createBillingAccount(savedPatient.getId().toString(), savedPatient.getName(), savedPatient.getEmail());
                log.info("Received response from billing service via GRPC: %s".formatted(response.toString()));
                return patientMapper.toResponseDto(savedPatient);
        }

        @Override
        public PatientResponseDto updatePatient(UUID id, PatientRequestDto patientRequestDto) {
                return patientRepository.findById(id)
                                .map(existingPatient -> {
                                        if (patientRepository
                                                        .existsByEmailAndIdNot(patientRequestDto.getEmail(), id)) {
                                                throw new EmailAlreadyExistsException(
                                                                "A patient with this email already exists",
                                                                patientRequestDto.getEmail());
                                        }
                                        PatientModel patient = patientMapper.toModel(patientRequestDto);
                                        patient.setId(id);
                                        patient.setRegisteredDate(existingPatient.getRegisteredDate());
                                        return patientMapper.toResponseDto(patientRepository.save(patient));
                                })
                                .orElseThrow(
                                                () -> new PatientNotFoundException("Patient not found with ID: ", id));

        }

        @Override
        public PatientResponseDto partialUpdatePatient(UUID id, PatientRequestDto patientRequestDto) {
                return patientRepository.findById(id)
                                .map(existingPatient -> {
                                        if (Optional.ofNullable(patientRequestDto.getEmail()).isPresent()
                                                        && patientRepository
                                                                        .existsByEmailAndIdNot(
                                                                                        patientRequestDto.getEmail(),
                                                                                        id)) {
                                                throw new EmailAlreadyExistsException(
                                                                "A patient with this email already exists",
                                                                patientRequestDto.getEmail());
                                        }
                                        Optional.ofNullable(patientRequestDto.getName())
                                                        .ifPresent(existingPatient::setName);
                                        Optional.ofNullable(patientRequestDto.getEmail())
                                                        .ifPresent(existingPatient::setEmail);
                                        Optional.ofNullable(patientRequestDto.getAddress())
                                                        .ifPresent(existingPatient::setAddress);
                                        Optional.ofNullable(patientRequestDto.getDateOfBirth())
                                                        .ifPresent(dob -> existingPatient
                                                                        .setDateOfBirth(LocalDate.parse(dob)));

                                        return patientMapper.toResponseDto(patientRepository.save(existingPatient));
                                })
                                .orElseThrow(
                                                () -> new PatientNotFoundException("Patient not found with ID: ", id));

        }

        @Override
        public void deletePatient(UUID id) {
                if (!patientRepository.existsById(id)) {
                        throw new PatientNotFoundException("Patient not found with ID: ", id);
                }
                patientRepository.deleteById(id);
        }

}