package com.pm.patientservice.config;

import java.time.LocalDate;
import java.util.Optional;

import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

        @Bean
        public ModelMapper modelMapper() {
                ModelMapper modelMapper = new ModelMapper();
                // modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);

                // Converter<UUID, String> uuidToStringConverter = ctx -> ctx.getSource() ==
                // null ? null : ctx.getSource().toString();
                // Converter<String, UUID> stringToUuidConverter = ctx -> ctx.getSource() ==
                // null ? null : UUID.fromString(ctx.getSource());

                Converter<LocalDate, String> localDateToStringConverter = ctx -> Optional.ofNullable(ctx.getSource())
                                .isEmpty() ? null : ctx.getSource().toString();
                Converter<String, LocalDate> stringToLocalDateConverter = ctx -> Optional.ofNullable(ctx.getSource())
                                .isEmpty()
                                                ? null
                                                : LocalDate.parse(ctx.getSource());

                // modelMapper.addMappings(new PropertyMap<PatientEntity, PatientResponseDto>()
                // {
                // @Override
                // protected void configure() {
                // using(uuidToStringConverter).map(source.getId(), destination.getId());
                // using(localDateToStringConverter).map(source.getDateOfBirth(),
                // destination.getDateOfBirth());
                // }
                // });

                // modelMapper.addMappings(new PropertyMap<PatientResponseDto, PatientEntity>()
                // {
                // @Override
                // protected void configure() {
                // using(stringToUuidConverter).map(source.getId(), destination.getId());
                // using(stringToLocalDateConverter).map(source.getDateOfBirth(),
                // destination.getDateOfBirth());
                // }
                // });

                // modelMapper.addConverter(uuidToStringConverter);
                // modelMapper.addConverter(stringToUuidConverter);

                modelMapper.addConverter(localDateToStringConverter);
                modelMapper.addConverter(stringToLocalDateConverter);

                // TypeMap<UUID, String> uuidToStringTypeMap =
                // modelMapper.createTypeMap(UUID.class, String.class);
                // uuidToStringTypeMap.setConverter(uuidToStringConverter);

                // TypeMap<String, UUID> stringToUuidTypeMap =
                // modelMapper.createTypeMap(String.class, UUID.class);
                // stringToUuidTypeMap.setConverter(stringToUuidConverter);

                TypeMap<LocalDate, String> localDateToStringTypeMap = modelMapper.createTypeMap(LocalDate.class,
                                String.class);
                localDateToStringTypeMap.setConverter(localDateToStringConverter);

                TypeMap<String, LocalDate> stringToLocalDateTypeMap = modelMapper.createTypeMap(String.class,
                                LocalDate.class);
                stringToLocalDateTypeMap.setConverter(stringToLocalDateConverter);

                modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
                modelMapper.getConfiguration().setSkipNullEnabled(true);
                return modelMapper;
        }

}
