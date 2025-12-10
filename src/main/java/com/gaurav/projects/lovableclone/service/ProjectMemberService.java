package com.gaurav.projects.lovableclone.service;

import com.gaurav.projects.lovableclone.dto.member.InviteMemberRequest;
import com.gaurav.projects.lovableclone.dto.member.MemberResponse;
import com.gaurav.projects.lovableclone.dto.member.UpdateMemberRoleRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProjectMemberService {
     List<MemberResponse> getProjectMembers(long projectId, Long userId);

     MemberResponse inviteMember(InviteMemberRequest request, Long projectId, Long userId);

     MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId);

     MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
