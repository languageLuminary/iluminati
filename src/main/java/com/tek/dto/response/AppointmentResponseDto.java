package com.tek.dto.response;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class AppointmentResponseDto {
    private Long appointmentId;
    private String patientName;
    private String problemDescription;
    private LocalDateTime appointmentDateTime;
    private SimpleUserDto user;
    private SimpleDoctorDto doctor;
}