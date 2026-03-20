package com.tek.service;

import com.tek.dto.request.AppointmentRequestDto;
import com.tek.dto.request.CommentRequestDto;
import com.tek.dto.response.AppointmentResponseDto;
import com.tek.dto.response.CommentResponseDto;
import com.tek.dto.response.DoctorResponseDto;

import java.util.List;

public interface UserService {
    List<CommentResponseDto> getAllComments();

    CommentResponseDto createComment(Long userId, CommentRequestDto requestDto);

    AppointmentResponseDto bookAppointment(Long userId, AppointmentRequestDto requestDto);

    List<DoctorResponseDto> searchDoctors(String query);

    void deleteComment(Long commentId);
}
