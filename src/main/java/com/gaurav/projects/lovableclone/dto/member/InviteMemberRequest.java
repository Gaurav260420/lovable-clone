package com.gaurav.projects.lovableclone.dto.member;

import com.gaurav.projects.lovableclone.enums.ProjectRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InviteMemberRequest(
        @Email
        @NotBlank
        String username,
        @NotNull
        ProjectRole role
) {
}
