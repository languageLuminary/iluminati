package com.tek.service.impl;

import com.tek.dto.request.*;
import com.tek.dto.response.*;
import com.tek.entity.Doctor;
import com.tek.entity.User;
import com.tek.entity.enums.Role;
import com.tek.exception.ApiException;
import com.tek.exception.ResourceNotFoundException;
import com.tek.repository.DoctorRepository;
import com.tek.repository.UserRepository;
import com.tek.security.JwtUtil;
import com.tek.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    // We inject these security-related beans to handle password encoding, authentication, and JWT generation.
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public UserResponseDto registerUser(UserRegisterRequestDto request) {
        if (userRepository.findByUserEmail(request.getUserEmail()).isPresent()) {
            throw new ApiException("Email already registered: " + request.getUserEmail());
        }

        User newUser = new User();
        newUser.setUserEmail(request.getUserEmail());
        // We must hash the password before saving it to the database for security.
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        newUser.setUserName(request.getUserName());

        // We manually set the audit fields for the new user.
        newUser.setCreatedAt(LocalDateTime.now());
        newUser.setUpdatedAt(LocalDateTime.now());
        newUser.setCreatedBy(request.getUserEmail());
        newUser.setUpdatedBy(request.getUserEmail());

        // This logic handles the assignment of the 'ADMIN' role, with a limit of 2 admins.
        if ("ADMIN".equalsIgnoreCase(request.getRole())) {
            long adminCount = userRepository.countByRole(Role.ADMIN);
            if (adminCount >= 2) throw new ApiException("Admin limit reached");
            newUser.setRole(Role.ADMIN);
        } else {
            newUser.setRole(Role.USER);
        }

        User savedUser = userRepository.save(newUser);
        return modelMapper.map(savedUser, UserResponseDto.class);
    }

    @Override
    public UserResponseDto loginUser(LoginRequestDto loginDto) {
        // 1. We use the AuthenticationManager to authenticate the user with the provided email and password. This will automatically verify the hashed password.
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getUserEmail(), loginDto.getPassword())
        );

        // 2. If authentication is successful, we fetch the user from the database to generate a JWT.
        User user = userRepository.findByUserEmail(loginDto.getUserEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // 3. We generate a JWT for the authenticated user.
        String token = jwtUtil.generateToken(user.getUserEmail());

        // 4. We return a response containing the user's details and the generated JWT.
        UserResponseDto response = modelMapper.map(user, UserResponseDto.class);
        response.setToken(token);
        return response;
    }

    @Override
    public DoctorResponseDto registerDoctor(DoctorRegisterRequestDto request) {
        if (doctorRepository.findByDoctorEmail(request.getDoctorEmail()).isPresent()) {
            throw new ApiException("Email already registered");
        }

        Doctor newDoctor = new Doctor();
        BeanUtils.copyProperties(request, newDoctor);
        // We must hash the password before saving it to the database for security.
        newDoctor.setPassword(passwordEncoder.encode(request.getPassword()));

        // We manually set the audit fields for the new doctor.
        newDoctor.setCreatedAt(LocalDateTime.now());
        newDoctor.setUpdatedAt(LocalDateTime.now());
        newDoctor.setCreatedBy(request.getDoctorEmail());
        newDoctor.setUpdatedBy(request.getDoctorEmail());

        Doctor savedDoctor = doctorRepository.save(newDoctor);
        return modelMapper.map(savedDoctor, DoctorResponseDto.class);
    }

    @Override
    public DoctorResponseDto loginDoctor(LoginRequestDto loginDto) {
        // 1. We use the AuthenticationManager to authenticate the doctor with the provided email and password.
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getUserEmail(), loginDto.getPassword())
        );

        // 2. If authentication is successful, we fetch the doctor from the database.
        Doctor doctor = doctorRepository.findByDoctorEmail(loginDto.getUserEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        // 3. We generate a JWT for the authenticated doctor.
        String token = jwtUtil.generateToken(doctor.getDoctorEmail());

        // 4. We return a response containing the doctor's details and the generated JWT.
        DoctorResponseDto response = modelMapper.map(doctor, DoctorResponseDto.class);
        response.setToken(token);
        return response;
    }
}