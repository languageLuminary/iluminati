package com.tek.config;

import com.tek.entity.User;
import com.tek.entity.enums.Role;
import com.tek.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class AppConfig {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    public CommandLineRunner createDefaultAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder, // We need to inject the PasswordEncoder to securely hash the default admin's password.
            @Value("${app.default-admin.email}") String adminEmail,
            @Value("${app.default-admin.password}") String adminPassword) {

        return args -> {
            long adminCount = userRepository.countByRole(Role.ADMIN);
            if (adminCount == 0) {
                if (userRepository.findByUserEmail(adminEmail).isEmpty()) {
                    User adminUser = new User();
                    adminUser.setUserEmail(adminEmail);

                    // We are encoding the password to ensure that the default admin's password is not stored in plain text.
                    adminUser.setPassword(passwordEncoder.encode(adminPassword));

                    adminUser.setUserName("Default Admin");
                    adminUser.setRole(Role.ADMIN);

                    // We are manually setting the audit fields because this user is created by the system at startup, not by a logged-in user.
                    adminUser.setCreatedBy("SYSTEM");
                    adminUser.setUpdatedBy("SYSTEM");
                    adminUser.setCreatedAt(LocalDateTime.now());
                    adminUser.setUpdatedAt(LocalDateTime.now());

                    userRepository.save(adminUser);
                    System.out.println("Default admin user created.");
                }
            } else {
                System.out.println("Admin account(s) already exist. No default admin will be created.");
            }
        };
    }
}