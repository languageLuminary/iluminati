package com.tek.controller;

import com.tek.constants.AppConstants;
import com.tek.dto.common.ApiResponseDto;
import com.tek.dto.response.LeaveResponseDto;
import com.tek.entity.enums.Role;
import com.tek.exception.UnauthorizedException;
import com.tek.service.AdminService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/leave-requests")
    public ResponseEntity<ApiResponseDto> getAllLeaveRequests() {

        List<LeaveResponseDto> requests = adminService.getAllLeaveRequests();
        return ResponseEntity.ok(
                new ApiResponseDto(AppConstants.STATUS_200, "Leave requests retrieved", requests)
        );
    }


    @DeleteMapping("/delete-comment")
    public ResponseEntity<ApiResponseDto> deleteComment(
            @PathVariable Long commentId) {

        adminService.deleteComment(commentId);
        return ResponseEntity.ok(
                new ApiResponseDto(AppConstants.STATUS_200, "Comment deleted successfully")
        );
    }

}