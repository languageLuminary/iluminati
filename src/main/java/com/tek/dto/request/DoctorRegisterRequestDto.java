package com.tek.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DoctorRegisterRequestDto {

    @NotBlank(message = "Doctor name cannot be empty")
    private String doctorName;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Please provide a valid email address")
    private String doctorEmail;

    @NotBlank(message = "Password cannot be empty")
    @Size(min = 6, message = "Password must be at least 6 characters long")
    private String password;

    @NotBlank(message = "Phone number cannot be empty")
    @Size(min = 10, max = 13, message = "Phone number must be between 10 and 13 digits")
    private String phoneNumber;

    @NotBlank(message = "Specialization cannot be empty")
    private String specialization;

    @NotBlank(message = "Location cannot be empty")
    private String location;
}