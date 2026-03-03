package com.silkandshine.auth.controller;

import com.silkandshine.auth.model.response.AdminUserResponse;
import com.silkandshine.auth.model.request.LoginRequest;
import com.silkandshine.auth.model.response.LoginResponse;
import com.silkandshine.auth.service.AuthService;
import com.silkandshine.base.model.BaseResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/auth")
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
            @RequestBody String refreshToken) {
        LoginResponse response = authService.refresh(refreshToken);
        return ResponseEntity.ok(BaseResponse.ok(response, "Token refreshed"));
    }

    @GetMapping("/me")
    public ResponseEntity<BaseResponse<AdminUserResponse>> me(
            Authentication authentication) {
        AdminUserResponse response = authService.getCurrentUser(authentication.getName());
        return ResponseEntity.ok(BaseResponse.ok(response));
    }
}
