package com.gaurav.projects.lovableclone.dto.auth;

import com.gaurav.projects.lovableclone.entity.User;

public record UserProfileResponse(
        Long id,
        String username,
        String name) {
}
