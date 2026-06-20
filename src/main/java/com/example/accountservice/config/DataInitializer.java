package com.example.accountservice.config;

import com.example.accountservice.domain.Role;
import com.example.accountservice.domain.User;
import com.example.accountservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("admin12345"));
                admin.setFirstName("System");
                admin.setLastName("Admin");
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);
            }
        };
    }
}
