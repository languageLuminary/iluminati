package com.tek.controller;

import com.tek.constants.AppConstants;
import com.tek.dto.common.ApiResponseDto;
import com.tek.dto.request.AppointmentRequestDto;
import com.tek.dto.request.CommentRequestDto;
import com.tek.dto.response.*;
import com.tek.entity.User;
import com.tek.exception.ResourceNotFoundException;
import com.tek.repository.UserRepository;
import com.tek.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository; // We inject the UserRepository to fetch user details from the database based on the email from the JWT.

    // This helper method is used to get the ID of the currently logged-in user from the Authentication object, which is populated by Spring Security from the JWT.
    private Long getLoggedInUserId(Authentication authentication) {
        String email = authentication.getName(); // We extract the email from the JWT, which is used as the principal.
        User user = userRepository.findByUserEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return user.getUserId();
    }

    @PostMapping("/comments")
    // We are replacing HttpSession with Authentication because we are now using JWT for authentication, which is stateless. The Authentication object contains the user's identity.
    public ResponseEntity<ApiResponseDto> createComment(@RequestBody CommentRequestDto requestDto, Authentication authentication) {
        Long userId = getLoggedInUserId(authentication); // We get the user ID from the authentication token to associate the comment with the correct user.
        CommentResponseDto comment = userService.createComment(userId, requestDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDto(AppConstants.STATUS_201, "Comment posted", comment));
    }

    @GetMapping("/comments")
    public ResponseEntity<ApiResponseDto> getAllComments() {
        List<CommentResponseDto> comments = userService.getAllComments();
        return ResponseEntity.ok(new ApiResponseDto(AppConstants.STATUS_200, "Comments retrieved", comments));
    }

    @PostMapping("/appointments")
    public ResponseEntity<ApiResponseDto> bookAppointment(@RequestBody AppointmentRequestDto requestDto, Authentication authentication) {
        Long userId = getLoggedInUserId(authentication);
        AppointmentResponseDto appointment = userService.bookAppointment(userId, requestDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDto(AppConstants.STATUS_201, "Appointment booked", appointment));
    }

    @GetMapping("/doctors/search")
    public ResponseEntity<ApiResponseDto> searchDoctors(@RequestParam(value = "query", required = false) String query) {
        List<DoctorResponseDto> doctors = userService.searchDoctors(query);
        return ResponseEntity.ok(new ApiResponseDto(AppConstants.STATUS_200, "Doctors retrieved", doctors));
    }

    @DeleteMapping("/delete-comment/{commentId}")
    public ResponseEntity<ApiResponseDto> deleteComment(@PathVariable Long commentId) {
        // We don't need to check the session here because Spring Security's filter chain will handle authorization based on the JWT.
        userService.deleteComment(commentId);
        return ResponseEntity.ok(new ApiResponseDto(AppConstants.STATUS_200, "Comment deleted successfully", null));
    }
}