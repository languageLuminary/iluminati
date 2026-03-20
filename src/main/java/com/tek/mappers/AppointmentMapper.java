package com.tek.mappers;

import com.tek.dto.request.AppointmentRequestDto;
import com.tek.dto.response.AppointmentResponseDto;
import com.tek.entity.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring", uses = {UserMapper.class, DoctorMapper.class})
public interface AppointmentMapper {

    @Mapping(source = "user", target = "user")
    @Mapping(source = "doctor", target = "doctor")
    AppointmentResponseDto appointmentToAppointmentResponseDto(Appointment appointment);

    List<AppointmentResponseDto> appointmentsToAppointmentResponseDtos(List<Appointment> appointments);

    // This mapping is intentionally left without a source-to-target mapping because we will be using BeanUtils in the service layer to perform the mapping.
    Appointment appointmentRequestDtoToAppointment(AppointmentRequestDto requestDto);
}