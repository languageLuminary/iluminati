package com.tek.service;

import com.tek.dto.request.LeaveRequestDto;
import com.tek.dto.response.AppointmentResponseDto;
import com.tek.dto.response.LeaveResponseDto;

import java.util.List;

public interface DoctorService {
    List<AppointmentResponseDto> getMyAppointments(Long doctorId);

    LeaveResponseDto applyForLeave(Long doctorId, LeaveRequestDto requestDto);

    List<LeaveResponseDto> getAllLeaveRequests(Long doctorId);
}
