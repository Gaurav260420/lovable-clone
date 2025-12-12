package com.gaurav.projects.lovableclone.dto.auth;

import com.gaurav.projects.lovableclone.entity.User;

public record UserProfileResponse(
        Long id,
        String email,
        String name,
        String avatarUrl
) {
}
