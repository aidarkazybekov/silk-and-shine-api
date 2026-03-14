package com.silkandshine.auth.service;

import com.silkandshine.auth.entity.AdminUser;
import com.silkandshine.auth.dto.response.AdminUserResponse;
import com.silkandshine.auth.repository.AdminUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminUserRepository repository;

    public AdminUser findByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));
    }

    public Optional<AdminUser> findByUsernameOptional(String username) {
        return repository.findByUsername(username);
    }

    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    public AdminUser save(AdminUser user) {
        return repository.save(user);
    }

    public AdminUserResponse toResponse(AdminUser user) {
        return AdminUserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
