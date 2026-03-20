package com.tek.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class AppointmentRequestDto {

    @NotNull(message = "Doctor ID cannot be null")
    private Long doctorId;

    @NotBlank(message = "Patient name cannot be empty")
    private String patientName;

    @NotBlank(message = "Problem description cannot be empty")
    private String problemDescription;

    @NotNull(message = "Appointment date/time cannot be null")
    @FutureOrPresent(message = "Appointment date must be in the present or future")
    private LocalDateTime appointmentDateTime;
}