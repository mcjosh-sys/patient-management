package com.pm.patientservice.mapper;

public interface Mapper<T, U, V> {

    U toResponseDto(T patientModel);

    T toModel(V patientRequestDto);

}
