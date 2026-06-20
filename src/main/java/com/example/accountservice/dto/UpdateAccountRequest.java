package com.example.accountservice.dto;

import com.example.accountservice.domain.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UpdateAccountRequest(
        @Email @Size(max = 100) String email,
        @Size(max = 50) String firstName,
        @Size(max = 50) String lastName,
        Role role,
        Boolean enabled
) {
}
