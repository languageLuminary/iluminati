package com.tek.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DoctorResponseDto {
    private String doctorName;
    private String doctorEmail;
    private String specialization;
    private String location;
    private String token;
}