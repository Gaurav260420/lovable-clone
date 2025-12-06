package com.gaurav.projects.lovableclone.dto.member;

import com.gaurav.projects.lovableclone.enums.ProjectRole;

public record InviteMemberRequest(String email, ProjectRole role) {
}
