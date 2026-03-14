package com.silkandshine.auth.controller;

import com.silkandshine.auth.dto.request.ChangePasswordRequest;
import com.silkandshine.auth.dto.request.RefreshRequest;
import com.silkandshine.auth.dto.response.AdminUserResponse;
import com.silkandshine.auth.dto.request.LoginRequest;
import com.silkandshine.auth.dto.response.LoginResponse;
import com.silkandshine.auth.service.AuthService;
import com.silkandshine.base.dto.BaseResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<BaseResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(BaseResponse.ok(response, "Login successful"));
    }

    @PostMapping("/refresh")
    public ResponseEntity<BaseResponse<LoginResponse>> refresh(
            @RequestBody RefreshRequest request) {
        LoginResponse response = authService.refresh(request.refreshToken());
        return ResponseEntity.ok(BaseResponse.ok(response, "Token refreshed"));
    }

    @GetMapping("/me")
    public ResponseEntity<BaseResponse<AdminUserResponse>> me(
            Authentication authentication) {
        AdminUserResponse response = authService.getCurrentUser(authentication.getName());
        return ResponseEntity.ok(BaseResponse.ok(response));
    }

    @PatchMapping("/change-password")
    public ResponseEntity<BaseResponse<Void>> changePassword(
            @Valid @RequestBody ChangePasswordRequest request,
            Authentication authentication) {
        authService.changePassword(authentication.getName(), request);
        return ResponseEntity.ok(BaseResponse.ok(null, "Password changed successfully"));
    }
}
