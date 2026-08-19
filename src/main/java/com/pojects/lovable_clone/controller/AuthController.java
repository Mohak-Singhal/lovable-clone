package com.pojects.lovable_clone.controller;

import com.pojects.lovable_clone.dto.auth.AuthResponse;
import com.pojects.lovable_clone.dto.auth.LoginRequest;
import com.pojects.lovable_clone.dto.auth.SignUpRequest;
import com.pojects.lovable_clone.dto.auth.UserProfileResponse;
import com.pojects.lovable_clone.service.AuthService;
import com.pojects.lovable_clone.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    public AuthService authService;
    public UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse>signup(SignUpRequest request){
        return ResponseEntity.ok(authService.signup(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }
    @PostMapping("/me")
    public ResponseEntity<UserProfileResponse> goProfile(){
        Long userId =1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }

}
