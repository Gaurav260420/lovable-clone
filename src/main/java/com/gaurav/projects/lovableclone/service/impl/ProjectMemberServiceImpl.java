package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.member.InviteMemberRequest;
import com.gaurav.projects.lovableclone.dto.member.MemberResponse;
import com.gaurav.projects.lovableclone.dto.member.UpdateMemberRoleRequest;
import com.gaurav.projects.lovableclone.entity.Project;
import com.gaurav.projects.lovableclone.entity.ProjectMember;
import com.gaurav.projects.lovableclone.entity.ProjectMemberId;
import com.gaurav.projects.lovableclone.entity.User;
import com.gaurav.projects.lovableclone.mapper.ProjectMapper;
import com.gaurav.projects.lovableclone.mapper.ProjectMemberMapper;
import com.gaurav.projects.lovableclone.repository.ProjectMemberRepo;
import com.gaurav.projects.lovableclone.repository.ProjectRepo;
import com.gaurav.projects.lovableclone.repository.UserRepo;
import com.gaurav.projects.lovableclone.service.ProjectMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectMemberServiceImpl implements ProjectMemberService {
    private final ProjectMemberRepo projectMemberRepo;
    private final ProjectRepo projectRepo;
    private final ProjectMemberMapper projectMemberMapper;
    private final UserRepo userRepo;

    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);
        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("You can't get Project Members for this User");
        }
        List<MemberResponse> memberResponseList = new ArrayList<>();
        memberResponseList.add(projectMemberMapper.toProjectMemberResponseFromOwner(project.getOwner()));
        memberResponseList.addAll(projectMemberRepo.findByIdProjectId(projectId).stream()
                .map(projectMemberMapper::toProjectMemberResponseFromMember)
                .toList());
        return memberResponseList;
    }

    @Override
    public MemberResponse inviteMember(InviteMemberRequest request, Long projectId, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);
        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("You can't Invite Member for this User");
        }
        User invitee = userRepo.findByEmail(request.email());
        if(invitee.getId().equals(userId)) {
            throw new RuntimeException("You can't Invite Userself");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, invitee.getId());
        if(projectMemberRepo.existsById(projectMemberId)) {
            throw new RuntimeException("You can't Invite once again");
        }
        ProjectMember member = ProjectMember.builder()
                .id(projectMemberId)
                .project(project)
                .user(invitee)
                .projectRole(request.role())
                .invitedAt(Instant.now())
                .build();

        projectMemberRepo.save(member);

        return projectMemberMapper.toProjectMemberResponseFromMember(member);
    }

    @Override
    public MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);
        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("You can't get Project Members for this User");
        }
        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        ProjectMember projectMember = projectMemberRepo.findById(projectMemberId).orElseThrow();
        projectMember.setProjectRole(request.role());
        projectMemberRepo.save(projectMember);
        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public Void deleteProjectMember(Long projectId, Long memberId, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);
        if(!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Not allowed to delete Project Member");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        if(!projectMemberRepo.existsById(projectMemberId)) {
            throw new RuntimeException("Member is not found");
        }
        projectMemberRepo.deleteById(projectMemberId);


        return null;
    }


    public Project getAccessibleProjectById(Long id, Long userId) {
        return projectRepo.findAccessibleProjectById(id, userId).orElseThrow();
    }
}
