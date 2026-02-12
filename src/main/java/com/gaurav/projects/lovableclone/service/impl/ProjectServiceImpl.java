package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.project.ProjectRequest;
import com.gaurav.projects.lovableclone.dto.project.ProjectResponse;
import com.gaurav.projects.lovableclone.dto.project.ProjectSummaryResponse;
import com.gaurav.projects.lovableclone.entity.Project;
import com.gaurav.projects.lovableclone.entity.ProjectMember;
import com.gaurav.projects.lovableclone.entity.ProjectMemberId;
import com.gaurav.projects.lovableclone.entity.User;
import com.gaurav.projects.lovableclone.enums.ProjectRole;
import com.gaurav.projects.lovableclone.error.BadRequestException;
import com.gaurav.projects.lovableclone.error.ResourceNotFoundException;
import com.gaurav.projects.lovableclone.mapper.ProjectMapper;
import com.gaurav.projects.lovableclone.repository.ProjectMemberRepo;
import com.gaurav.projects.lovableclone.repository.ProjectRepo;
import com.gaurav.projects.lovableclone.repository.UserRepo;
import com.gaurav.projects.lovableclone.security.AuthUtil;
import com.gaurav.projects.lovableclone.service.ProjectService;
import com.gaurav.projects.lovableclone.service.SubscriptionService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@Transactional
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class ProjectServiceImpl implements ProjectService {

    ProjectRepo projectRepo;
    UserRepo userRepo;
    ProjectMapper projectMapper;
    ProjectMemberRepo projectMemberRepo;
    AuthUtil authUtil;
    SubscriptionService subscriptionService;

    @Override
    public ProjectResponse createProject(ProjectRequest request) {
        if(!subscriptionService.canCreateNewProject()){
            throw new BadRequestException("User cannot create a new project with current Plan, Upgrade plan now.");
        }

        Long userId = authUtil.currentUserId();
//        User ower = userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User",userId.toString()));
        User owner = userRepo.getReferenceById(userId);

        Project project = Project.builder()
                .name(request.name())
                .isPublic(false)
                .build();
        ProjectMemberId projectMemberId = new ProjectMemberId(project.getId(), owner.getId());
        ProjectMember projectMember = ProjectMember.builder()
                .id(projectMemberId)
                .projectRole(ProjectRole.OWNER)
                .user(owner)
                .acceptedAt(Instant.now())
                .invitedAt(Instant.now())
                .project(project)
                .build();
        projectMemberRepo.save(projectMember);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public List<ProjectSummaryResponse> getUserProjects() {
//        return projectRepo.findAllAccessibleByUser(userId)
//                .stream()
//                .map(project -> projectMapper.toProjectSummaryResponse(project))
//                .collect(Collectors.toList());
        Long userId = authUtil.currentUserId();
        var projects = projectRepo.findAllAccessibleByUser(userId);
        return projectMapper.toListProjectSummaryResponses(projects);
    }

    @Override
    @PreAuthorize("@security.canViewProject(#projectId)")
    public ProjectResponse getUserProjectById(Long projectId) {
        Long userId = authUtil.currentUserId();
        Project project =getAccessibleProjectById(projectId,userId);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    @PreAuthorize(("@security.canEditProject(#projectId)"))
    public ProjectResponse updateProject(Long projectId, ProjectRequest request) {
        Long userId = authUtil.currentUserId();
        Project project =getAccessibleProjectById(projectId,userId);
        project.setName(request.name());
        project = projectRepo.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    @PreAuthorize(("@security.canDeleteProject(#projectId)"))
    public void softDelete(Long projectId) {
        Long userId = authUtil.currentUserId();
        Project project =getAccessibleProjectById(projectId,userId);
        project.setDeletedAt(Instant.now());
        projectRepo.save(project);
    }

    public Project getAccessibleProjectById(Long projectId,Long userId) {
        return projectRepo.findAccessibleProjectById(projectId,userId).orElseThrow(()-> new ResourceNotFoundException(
                "project",projectId.toString())
        );
    }
}
