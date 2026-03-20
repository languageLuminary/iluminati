package com.tek.service;

import com.tek.dto.response.LeaveResponseDto;

import java.util.List;

public interface AdminService {
    List<LeaveResponseDto> getAllLeaveRequests();

    void deleteComment(Long commentId);
}
