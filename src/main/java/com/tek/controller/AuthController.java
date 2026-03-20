package com.tek.controller;

import com.tek.constants.AppConstants;
import com.tek.dto.response.UserResponseDto;
import com.tek.dto.common.ApiResponseDto;
import com.tek.dto.request.DoctorRegisterRequestDto;
import com.tek.dto.request.LoginRequestDto;
import com.tek.dto.request.UserRegisterRequestDto;
import com.tek.dto.response.DoctorResponseDto;
import com.tek.dto.response.UserResponseDto;
import com.tek.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register/user")
    public ResponseEntity<ApiResponseDto> registerUser(@Valid @RequestBody UserRegisterRequestDto request) {
        UserResponseDto user = authService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDto(AppConstants.STATUS_201, AppConstants.MESSAGE_201, user));
    }

    // We are removing the HttpSession from the method signature because we are now using JWT for authentication, which is stateless.
    @PostMapping("/login/user")
    public ResponseEntity<ApiResponseDto> loginUser(@Valid @RequestBody LoginRequestDto loginDto) {
        UserResponseDto user = authService.loginUser(loginDto); // The service will now return a token inside the 'user' object.
        return ResponseEntity.ok(new ApiResponseDto(AppConstants.STATUS_200, AppConstants.MESSAGE_200, user));
    }

    @PostMapping("/register/doctor")
    public ResponseEntity<ApiResponseDto> registerDoctor(@Valid @RequestBody DoctorRegisterRequestDto request) {
        DoctorResponseDto doctor = authService.registerDoctor(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDto(AppConstants.STATUS_201, "Doctor registered successfully", doctor));
    }

    // We are removing the HttpSession from the method signature because we are now using JWT for authentication, which is stateless.
    @PostMapping("/login/doctor")
    public ResponseEntity<ApiResponseDto> loginDoctor(@Valid @RequestBody LoginRequestDto loginDto) {
        DoctorResponseDto doctor = authService.loginDoctor(loginDto);
        return ResponseEntity.ok(new ApiResponseDto(AppConstants.STATUS_200, AppConstants.MESSAGE_200, doctor));
    }
}