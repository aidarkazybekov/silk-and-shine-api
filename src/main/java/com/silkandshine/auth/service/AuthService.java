package com.silkandshine.auth.service;

import com.silkandshine.auth.entity.AdminUser;
import com.silkandshine.auth.dto.request.ChangePasswordRequest;
import com.silkandshine.auth.dto.request.LoginRequest;
import com.silkandshine.auth.dto.response.AdminUserResponse;
import com.silkandshine.auth.dto.response.LoginResponse;
import com.silkandshine.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AdminService adminUserService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public LoginResponse login(LoginRequest request) {
        AdminUser user = adminUserService.findByUsername(request.getUsername());

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid username or password");
        }

        return buildLoginResponse(user);
    }

    public LoginResponse refresh(String refreshToken) {
        if (!jwtService.isTokenValid(refreshToken) || !jwtService.isRefreshToken(refreshToken)) {
            throw new BadCredentialsException("Invalid refresh token");
        }

        String username = jwtService.extractUsername(refreshToken);
        AdminUser user = adminUserService.findByUsername(username);

        return buildLoginResponse(user);
    }

    public AdminUserResponse getCurrentUser(String username) {
        AdminUser user = adminUserService.findByUsername(username);
        return adminUserService.toResponse(user);
    }

    public void changePassword(String username, ChangePasswordRequest request) {
        AdminUser user = adminUserService.findByUsername(username);

        if (!passwordEncoder.matches(request.currentPassword(), user.getPasswordHash())) {
            throw new BadCredentialsException("Current password is incorrect");
        }

        user.setPasswordHash(passwordEncoder.encode(request.newPassword()));
        user.setPasswordChangeRequired(false);
        adminUserService.save(user);
    }

    private LoginResponse buildLoginResponse(AdminUser user) {
        return LoginResponse.builder()
                .accessToken(jwtService.generateAccessToken(user.getUsername()))
                .refreshToken(jwtService.generateRefreshToken(user.getUsername()))
                .username(user.getUsername())
                .passwordChangeRequired(user.getPasswordChangeRequired())
                .build();
    }
}

/**
 * The core auth business logic. Three operations matching the three auth endpoints.
 * login — finds user by username, verifies password with BCrypt's matches(). Same error message for both "wrong username" and "wrong password" — prevents username enumeration attacks. Returns both tokens on success.
 * refresh — validates the refresh token (is it valid? is it actually a refresh token, not an access token?). Then checks the user still exists in the DB (in case the admin was deleted after the token was issued). Returns a fresh pair of tokens.
 * getCurrentUser — looks up the user by username (extracted from the JWT by the controller) and returns a safe AdminUserResponse without the password hash.
 * PasswordEncoder — injected by Spring. We'll configure a BCryptPasswordEncoder bean in SecurityConfig later.
 * Uses BadCredentialsException from Spring Security — we'll catch this in the global exception handler and return a 401.
 */
