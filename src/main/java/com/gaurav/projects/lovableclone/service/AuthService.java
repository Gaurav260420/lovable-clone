package com.gaurav.projects.lovableclone.service;

import com.gaurav.projects.lovableclone.dto.auth.AuthResponse;
import com.gaurav.projects.lovableclone.dto.auth.LoginRequest;
import com.gaurav.projects.lovableclone.dto.auth.SignupRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service

public interface AuthService {
     AuthResponse login(LoginRequest request);

     AuthResponse signup(SignupRequest signupRequest);
}
