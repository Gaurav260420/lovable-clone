package com.gaurav.projects.lovableclone.dto.member;

import com.gaurav.projects.lovableclone.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long userId,
        String username,
        String name,
        String avatarUrl,
        ProjectRole projectRole,
        Instant invitedAt
) {
}
