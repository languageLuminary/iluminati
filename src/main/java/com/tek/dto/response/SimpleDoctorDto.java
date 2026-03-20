package com.tek.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimpleDoctorDto {
    private Long doctorId;
    private String doctorName;
    private String specialization;
}