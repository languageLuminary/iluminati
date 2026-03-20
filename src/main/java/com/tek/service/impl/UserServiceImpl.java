package com.tek.service.impl;

import com.tek.dto.request.AppointmentRequestDto;
import com.tek.dto.request.CommentRequestDto;
import com.tek.dto.response.AppointmentResponseDto;
import com.tek.dto.response.CommentResponseDto;
import com.tek.dto.response.DoctorResponseDto;
import com.tek.entity.Appointment;
import com.tek.entity.Comment;
import com.tek.entity.Doctor;
import com.tek.entity.User;
import com.tek.exception.ResourceNotFoundException;
import com.tek.mappers.AppointmentMapper;
import com.tek.mappers.CommentMapper;
import com.tek.mappers.DoctorMapper;
import com.tek.repository.AppointmentRepository;
import com.tek.repository.CommentRepository;
import com.tek.repository.DoctorRepository;
import com.tek.repository.UserRepository;
import com.tek.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;
    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;
    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;

    @Override
    public List<CommentResponseDto> getAllComments() {
        List<Comment> comments = commentRepository.findAll();
        return commentMapper.commentsToCommentResponseDtos(comments);
    }

    @Override
    public CommentResponseDto createComment(Long userId, CommentRequestDto requestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Comment comment = new Comment();
        comment.setUser(user);
        comment.setCommentBody(requestDto.getCommentBody());

        // We are manually setting the audit fields because we are not using Spring Data Auditing for this entity.
        comment.setCreatedAt(LocalDateTime.now());
        comment.setUpdatedAt(LocalDateTime.now());
        comment.setCreatedBy(user.getUserEmail());
        comment.setUpdatedBy(user.getUserEmail());

        Comment savedComment = commentRepository.save(comment);
        return commentMapper.commentToCommentResponseDto(savedComment);
    }

    @Override
    public AppointmentResponseDto bookAppointment(Long userId, AppointmentRequestDto requestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Doctor doctor = doctorRepository.findById(requestDto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + requestDto.getDoctorId()));

        Appointment appointment = new Appointment();
        BeanUtils.copyProperties(requestDto, appointment);

        appointment.setUser(user);
        appointment.setDoctor(doctor);

        // We are manually setting the audit fields because we are not using Spring Data Auditing for this entity.
        appointment.setCreatedAt(LocalDateTime.now());
        appointment.setUpdatedAt(LocalDateTime.now());
        appointment.setCreatedBy(user.getUserEmail());
        appointment.setUpdatedBy(user.getUserEmail());

        Appointment savedAppointment = appointmentRepository.save(appointment);
        return appointmentMapper.appointmentToAppointmentResponseDto(savedAppointment);
    }

    @Override
    public List<DoctorResponseDto> searchDoctors(String query) {
        List<Doctor> doctors;
        if (query == null || query.trim().isEmpty()) {
            doctors = doctorRepository.findAll();
        } else {
            doctors = doctorRepository.searchDoctors(query.trim());
        }
        return doctorMapper.doctorsToDoctorResponseDtos(doctors);
    }


    @Override
    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id: " + commentId));
        commentRepository.delete(comment);
    }
}