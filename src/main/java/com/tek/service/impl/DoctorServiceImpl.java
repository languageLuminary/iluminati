package com.tek.service.impl;

import com.tek.dto.request.LeaveRequestDto;
import com.tek.dto.response.AppointmentResponseDto;
import com.tek.dto.response.LeaveResponseDto;
import com.tek.entity.Appointment;
import com.tek.entity.Doctor;
import com.tek.entity.LeaveRequest;
import com.tek.entity.enums.LeaveStatus;
import com.tek.exception.ResourceNotFoundException;
import com.tek.mappers.AppointmentMapper;
import com.tek.mappers.LeaveMapper;
import com.tek.repository.AppointmentRepository;
import com.tek.repository.DoctorRepository;
import com.tek.repository.LeaveRequestRepository;
import com.tek.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;
    private final DoctorRepository doctorRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final LeaveMapper leaveMapper;
    private final ModelMapper modelMapper;

    @Override
    public List<AppointmentResponseDto> getMyAppointments(Long doctorId) {
        if (!doctorRepository.existsById(doctorId)) {
            throw new ResourceNotFoundException("Doctor not found with id: " + doctorId);
        }

        List<Appointment> appointments = appointmentRepository.findByDoctorDoctorId(doctorId);
        return appointmentMapper.appointmentsToAppointmentResponseDtos(appointments);
    }

    @Override
    public LeaveResponseDto applyForLeave(Long doctorId, LeaveRequestDto requestDto) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorId));

        LeaveRequest leaveRequest = modelMapper.map(requestDto, LeaveRequest.class);

        leaveRequest.setDoctor(doctor);
        leaveRequest.setStatus(LeaveStatus.PENDING);

        // We are manually setting the audit fields because we are not using Spring Data Auditing for this entity.
        leaveRequest.setCreatedAt(LocalDateTime.now());
        leaveRequest.setUpdatedAt(LocalDateTime.now());
        leaveRequest.setCreatedBy(doctor.getDoctorEmail());
        leaveRequest.setUpdatedBy(doctor.getDoctorEmail());

        LeaveRequest savedRequest = leaveRequestRepository.save(leaveRequest);
        return leaveMapper.leaveRequestToLeaveResponseDto(savedRequest);
    }

    @Override
    public List<LeaveResponseDto> getAllLeaveRequests(Long doctorId) {
        List<LeaveRequest> leaveList = leaveRequestRepository.findAllById(List.of(doctorId));
        return leaveMapper.leaveRequestsToLeaveResponseDtos(leaveList);
    }
}
