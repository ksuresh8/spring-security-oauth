package com.example.accountservice.dto;

import com.example.accountservice.domain.Role;
import com.example.accountservice.domain.User;

import java.time.Instant;

public record AccountResponse(
        Long id,
        String username,
        String email,
        String firstName,
        String lastName,
        Role role,
        boolean enabled,
        Instant createdAt,
        Instant updatedAt
) {
    public static AccountResponse from(User user) {
        return new AccountResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getRole(),
                user.isEnabled(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
