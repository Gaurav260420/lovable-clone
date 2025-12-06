package com.gaurav.projects.lovableclone.dto.auth;

public record UserProfileResponse(
        Long id,
        String email,
        String name,
        String user
) {
}
