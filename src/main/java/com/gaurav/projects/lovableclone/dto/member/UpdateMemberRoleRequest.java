package com.gaurav.projects.lovableclone.dto.member;

import com.gaurav.projects.lovableclone.enums.ProjectRole;
import jakarta.validation.constraints.NotNull;

public record UpdateMemberRoleRequest(
        @NotNull ProjectRole role) {
}
