package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.controller.AuthController;
import com.gaurav.projects.lovableclone.dto.auth.AuthResponse;
import com.gaurav.projects.lovableclone.dto.auth.LoginRequest;
import com.gaurav.projects.lovableclone.dto.auth.SignupRequest;
import com.gaurav.projects.lovableclone.entity.User;
import com.gaurav.projects.lovableclone.error.BadRequestException;
import com.gaurav.projects.lovableclone.mapper.UserMapper;
import com.gaurav.projects.lovableclone.repository.UserRepo;
import com.gaurav.projects.lovableclone.service.AuthService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class AuthServiceImpl implements AuthService {
    UserRepo userRepo;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;


    @Override
    public AuthResponse signup(SignupRequest signupRequest) {
        userRepo.findByUsername(signupRequest.username()).ifPresent(user ->{
            throw new BadRequestException("User already exits with username: "+signupRequest.username());
        });
        User user = userMapper.toEntity(signupRequest);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user);

        return new AuthResponse("dummy",userMapper.toUserProfileResponse(user));
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }


}
