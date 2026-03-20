package com.tek.service;

import com.tek.dto.response.DoctorResponseDto;
import com.tek.dto.response.UserResponseDto;
import com.tek.dto.request.DoctorRegisterRequestDto;
import com.tek.dto.request.LoginRequestDto;
import com.tek.dto.request.UserRegisterRequestDto;
import jakarta.servlet.http.HttpSession;

public interface AuthService {
    UserResponseDto registerUser(UserRegisterRequestDto userRegisterRequestDto);

    UserResponseDto loginUser(LoginRequestDto loginDto);

    DoctorResponseDto registerDoctor(DoctorRegisterRequestDto registerRequestDto);

    DoctorResponseDto loginDoctor(LoginRequestDto loginDto);
}
