package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.auth.UserProfileResponse;
import com.gaurav.projects.lovableclone.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public UserProfileResponse getProfile(Long userId) {
        return null;
    }
}
