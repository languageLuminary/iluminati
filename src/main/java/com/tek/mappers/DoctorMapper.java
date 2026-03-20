package com.tek.mappers;

import com.tek.dto.response.DoctorResponseDto;
import com.tek.dto.response.SimpleDoctorDto;
import com.tek.entity.Doctor;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface DoctorMapper {
    SimpleDoctorDto doctorToSimpleDoctorDto(Doctor doctor);
    DoctorResponseDto doctorToDoctorResponseDto(Doctor doctor);
    List<DoctorResponseDto> doctorsToDoctorResponseDtos(List<Doctor> doctors);
}