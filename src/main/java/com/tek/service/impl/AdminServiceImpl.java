package com.tek.service.impl;

import com.tek.dto.response.LeaveResponseDto;
import com.tek.entity.Comment;
import com.tek.entity.LeaveRequest;
import com.tek.exception.ResourceNotFoundException;
import com.tek.mappers.LeaveMapper;
import com.tek.repository.CommentRepository;
import com.tek.repository.LeaveRequestRepository;
import com.tek.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final LeaveMapper leaveMapper;
    private final CommentRepository commentRepository;



    @Override
    public List<LeaveResponseDto> getAllLeaveRequests() {
        // We are fetching all leave requests and sorting them by creation date in descending order to show the newest requests first.
        List<LeaveRequest> requests = leaveRequestRepository.findAll(
                Sort.by(Sort.Direction.DESC, "createdAt")
        );
        return leaveMapper.leaveRequestsToLeaveResponseDtos(requests);
    }

    @Override
    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id: " + commentId));

        commentRepository.delete(comment);
    }
}
