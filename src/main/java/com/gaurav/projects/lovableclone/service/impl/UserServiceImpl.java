package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.auth.UserProfileResponse;
import com.gaurav.projects.lovableclone.error.ResourceNotFoundException;
import com.gaurav.projects.lovableclone.repository.UserRepo;
import com.gaurav.projects.lovableclone.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
@Service
public class UserServiceImpl implements UserService, UserDetailsService {
    UserRepo userRepo;

    @Override
    public UserProfileResponse getProfile(Long userId) {
        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepo.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("User is not exits with: ",username));
    }
}
