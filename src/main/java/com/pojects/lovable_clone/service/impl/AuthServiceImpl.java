package com.pojects.lovable_clone.service.impl;

import com.pojects.lovable_clone.dto.auth.AuthResponse;
import com.pojects.lovable_clone.dto.auth.LoginRequest;
import com.pojects.lovable_clone.dto.auth.SignUpRequest;
import com.pojects.lovable_clone.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse signup(SignUpRequest request) {
        return null;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }
}
