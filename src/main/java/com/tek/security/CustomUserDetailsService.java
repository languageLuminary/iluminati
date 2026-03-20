package com.tek.security;

import com.tek.entity.Doctor;
import com.tek.entity.User;
import com.tek.repository.DoctorRepository;
import com.tek.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // 1. Check User Table
        Optional<User> user = userRepository.findByUserEmail(email);
        if (user.isPresent()) {
            return user.get();
        }

        // 2. Check Doctor Table
        Optional<Doctor> doctor = doctorRepository.findByDoctorEmail(email);
        if (doctor.isPresent()) {
            return doctor.get();
        }

        throw new UsernameNotFoundException("User not found");
    }
}