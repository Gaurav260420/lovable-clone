package com.gaurav.projects.lovableclone.controller;

import com.gaurav.projects.lovableclone.dto.auth.AuthResponse;
import com.gaurav.projects.lovableclone.dto.auth.LoginRequest;
import com.gaurav.projects.lovableclone.dto.auth.SignupRequest;
import com.gaurav.projects.lovableclone.dto.auth.UserProfileResponse;
import com.gaurav.projects.lovableclone.service.AuthService;
import com.gaurav.projects.lovableclone.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@RequestBody SignupRequest signupRequest) {
        return ResponseEntity.ok(authService.signup(signupRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> getProfile(){
        Long userId = 1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }





}
