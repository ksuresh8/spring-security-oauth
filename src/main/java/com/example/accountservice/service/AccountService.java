package com.example.accountservice.service;

import com.example.accountservice.domain.Role;
import com.example.accountservice.domain.User;
import com.example.accountservice.dto.AccountResponse;
import com.example.accountservice.dto.UpdateAccountRequest;
import com.example.accountservice.exception.ConflictException;
import com.example.accountservice.exception.ResourceNotFoundException;
import com.example.accountservice.repository.UserRepository;
import com.example.accountservice.exception.UnauthorizedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccountService {

    private final UserRepository userRepository;

    public AccountService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AccountResponse getCurrentAccount() {
        return AccountResponse.from(getCurrentUser());
    }

    @Transactional
    public AccountResponse updateCurrentAccount(UpdateAccountRequest request) {
        User user = getCurrentUser();
        applyUpdates(user, request, false);
        return AccountResponse.from(userRepository.save(user));
    }

    public List<AccountResponse> getAllAccounts() {
        return userRepository.findAll().stream()
                .map(AccountResponse::from)
                .toList();
    }

    public AccountResponse getAccountById(Long id) {
        return AccountResponse.from(findUserById(id));
    }

    @Transactional
    public AccountResponse updateAccount(Long id, UpdateAccountRequest request) {
        User user = findUserById(id);
        applyUpdates(user, request, true);
        return AccountResponse.from(userRepository.save(user));
    }

    @Transactional
    public void deleteAccount(Long id) {
        User user = findUserById(id);
        userRepository.delete(user);
    }

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof Jwt jwt)) {
            throw new UnauthorizedException("Invalid authentication");
        }
        Long userId = jwt.getClaim("userId");
        if (userId == null) {
            throw new UnauthorizedException("Missing user identity in token");
        }
        return findUserById(userId);
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));
    }

    private void applyUpdates(User user, UpdateAccountRequest request, boolean adminUpdate) {
        if (request.email() != null && !request.email().equals(user.getEmail())) {
            if (userRepository.existsByEmail(request.email())) {
                throw new ConflictException("Email already exists");
            }
            user.setEmail(request.email());
        }
        if (request.firstName() != null) {
            user.setFirstName(request.firstName());
        }
        if (request.lastName() != null) {
            user.setLastName(request.lastName());
        }
        if (adminUpdate) {
            if (request.role() != null) {
                user.setRole(request.role());
            }
            if (request.enabled() != null) {
                user.setEnabled(request.enabled());
            }
        }
    }
}
