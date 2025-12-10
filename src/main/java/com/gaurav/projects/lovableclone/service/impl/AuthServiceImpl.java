package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.controller.AuthController;
import com.gaurav.projects.lovableclone.dto.auth.AuthResponse;
import com.gaurav.projects.lovableclone.dto.auth.LoginRequest;
import com.gaurav.projects.lovableclone.dto.auth.SignupRequest;
import com.gaurav.projects.lovableclone.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }

    @Override
    public AuthResponse signup(SignupRequest signupRequest) {
        return null;
    }
}
