package com.tek.controller;

import com.tek.constants.AppConstants;
import com.tek.dto.common.ApiResponseDto;
import com.tek.dto.request.LeaveRequestDto;
import com.tek.dto.response.*;
import com.tek.entity.Doctor;
import com.tek.exception.ResourceNotFoundException;
import com.tek.repository.DoctorRepository;
import com.tek.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;
    private final DoctorRepository doctorRepository; // We inject the DoctorRepository to fetch doctor details from the database based on the email from the JWT.

    private Long getLoggedInDoctorId(Authentication authentication) {
        String email = authentication.getName();
        Doctor doctor = doctorRepository.findByDoctorEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));
        return doctor.getDoctorId();
    }

    @GetMapping("/my-appointments")
    public ResponseEntity<ApiResponseDto> getMyAppointments(Authentication authentication) {
        Long doctorId = getLoggedInDoctorId(authentication);
        List<AppointmentResponseDto> appointments = doctorService.getMyAppointments(doctorId);
        return ResponseEntity.ok(
                new ApiResponseDto(AppConstants.STATUS_200, "Appointments retrieved", appointments)
        );
    }

    @GetMapping("/all-leave-requests")
    public ResponseEntity<ApiResponseDto> getAllLeaveRequests(Authentication authentication) {
        Long doctorId = getLoggedInDoctorId(authentication);
        List<LeaveResponseDto> requests = doctorService.getAllLeaveRequests(doctorId);
        return ResponseEntity.ok(
                new ApiResponseDto(AppConstants.STATUS_200, "Leave requests retrieved", requests)
        );
    }

    @PostMapping("/leave-request")
    public ResponseEntity<ApiResponseDto> applyForLeave(@RequestBody LeaveRequestDto requestDto, Authentication authentication) {
        Long doctorId = getLoggedInDoctorId(authentication);
        LeaveResponseDto leaveRequest = doctorService.applyForLeave(doctorId, requestDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDto(AppConstants.STATUS_201, "Leave request submitted", leaveRequest));
    }
}