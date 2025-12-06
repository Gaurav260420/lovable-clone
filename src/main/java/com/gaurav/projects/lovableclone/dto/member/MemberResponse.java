package com.gaurav.projects.lovableclone.dto.member;

import com.gaurav.projects.lovableclone.enums.ProjectRole;

public record MemberResponse(
        Long id,
        String email,
        String name,
        String avatarUrl,
        ProjectRole role
) {
}
