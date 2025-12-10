package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.member.InviteMemberRequest;
import com.gaurav.projects.lovableclone.dto.member.MemberResponse;
import com.gaurav.projects.lovableclone.dto.member.UpdateMemberRoleRequest;
import com.gaurav.projects.lovableclone.service.ProjectMemberService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProjectMemberServiceImpl implements ProjectMemberService {
    @Override
    public List<MemberResponse> getProjectMembers(long projectId, Long userId) {
        return List.of();
    }

    @Override
    public MemberResponse inviteMember(InviteMemberRequest request, Long projectId, Long userId) {
        return null;
    }

    @Override
    public MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId) {
        return null;
    }

    @Override
    public MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId) {
        return null;
    }
}
