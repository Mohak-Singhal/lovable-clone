package com.pojects.lovable_clone.service;



import com.pojects.lovable_clone.dto.auth.AuthResponse;
import com.pojects.lovable_clone.dto.auth.LoginRequest;
import com.pojects.lovable_clone.dto.auth.SignUpRequest;


public interface AuthService {



    AuthResponse signup(SignUpRequest request);
    AuthResponse login(LoginRequest request);



}
