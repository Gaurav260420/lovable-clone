package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.project.ProjectRequest;
import com.gaurav.projects.lovableclone.dto.project.ProjectResponse;
import com.gaurav.projects.lovableclone.dto.project.ProjectSummaryResponse;
import com.gaurav.projects.lovableclone.entity.Project;
import com.gaurav.projects.lovableclone.entity.ProjectMember;
import com.gaurav.projects.lovableclone.entity.ProjectMemberId;
import com.gaurav.projects.lovableclone.entity.User;
import com.gaurav.projects.lovableclone.enums.ProjectRole;
import com.gaurav.projects.lovableclone.error.ResourceNotFoundException;
import com.gaurav.projects.lovableclone.mapper.ProjectMapper;
import com.gaurav.projects.lovableclone.repository.ProjectMemberRepo;
import com.gaurav.projects.lovableclone.repository.ProjectRepo;
import com.gaurav.projects.lovableclone.repository.UserRepo;
import com.gaurav.projects.lovableclone.security.AuthUtil;
import com.gaurav.projects.lovableclone.service.ProjectService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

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

    @Override
    public ProjectResponse createProject(ProjectRequest request) {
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
    public ProjectResponse getUserProjectById(Long id) {
        Long userId = authUtil.currentUserId();
        Project project =getAccessibleProjectById(id,userId);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public ProjectResponse updateProject(Long id, ProjectRequest request) {
        Long userId = authUtil.currentUserId();
        Project project =getAccessibleProjectById(id,userId);
        project.setName(request.name());
        project = projectRepo.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public void softDelete(Long id) {
        Long userId = authUtil.currentUserId();
        Project project =getAccessibleProjectById(id,userId);
        project.setDeletedAt(Instant.now());
        projectRepo.save(project);
    }

    public Project getAccessibleProjectById(Long projectId,Long userId) {
        return projectRepo.findAccessibleProjectById(projectId,userId).orElseThrow(()-> new ResourceNotFoundException(
                "project",projectId.toString())
        );
    }
}
