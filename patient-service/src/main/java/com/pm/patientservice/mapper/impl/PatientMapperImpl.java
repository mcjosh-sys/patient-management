package com.pm.patientservice.mapper.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.pm.patientservice.dto.PatientRequestDto;
import com.pm.patientservice.dto.PatientResponseDto;
import com.pm.patientservice.mapper.Mapper;
import com.pm.patientservice.model.PatientModel;

@Component
public class PatientMapperImpl implements Mapper<PatientModel,PatientResponseDto,PatientRequestDto> {

    private final ModelMapper modelMapper;

    public PatientMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public PatientResponseDto toResponseDto(PatientModel patientModel) {
        return this.modelMapper.map(patientModel, PatientResponseDto.class);
    }

    @Override
    public PatientModel toModel(PatientRequestDto patientRequestDto) {
        return this.modelMapper.map(patientRequestDto, PatientModel.class);
    }
    
}
