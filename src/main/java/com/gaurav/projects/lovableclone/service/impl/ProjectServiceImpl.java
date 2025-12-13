package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.project.ProjectRequest;
import com.gaurav.projects.lovableclone.dto.project.ProjectResponse;
import com.gaurav.projects.lovableclone.dto.project.ProjectSummaryResponse;
import com.gaurav.projects.lovableclone.entity.Project;
import com.gaurav.projects.lovableclone.entity.User;
import com.gaurav.projects.lovableclone.mapper.ProjectMapper;
import com.gaurav.projects.lovableclone.repository.ProjectRepo;
import com.gaurav.projects.lovableclone.repository.UserRepo;
import com.gaurav.projects.lovableclone.service.ProjectService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {
    @Autowired
    private ProjectRepo projectRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ProjectMapper projectMapper;

    @Override
    public ProjectResponse createProject(ProjectRequest request, Long userId) {
        User ower = userRepo.findById(userId).orElseThrow();
        Project project = Project.builder()
                .name(request.name())
                .owner(ower)
                .isPublic(false)
                .build();
        project= projectRepo.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public List<ProjectSummaryResponse> getUserProjects(Long userId) {
//        return projectRepo.findAllAccessibleByUser(userId)
//                .stream()
//                .map(project -> projectMapper.toProjectSummaryResponse(project))
//                .collect(Collectors.toList());

        var projects = projectRepo.findAllAccessibleByUser(userId);
        return projectMapper.toListProjectSummaryResponses(projects);
    }

    @Override
    public ProjectResponse getUserProjectById(Long id, Long userId) {
        Project project =getAccessibleProjectById(id,userId);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public ProjectResponse updateProject(Long id, ProjectRequest request, Long userId) {
        Project project =getAccessibleProjectById(id,userId);
        if(!project.getOwner().getId().equals(userId)){
            throw new RuntimeException("You are npt allow to update the name");
        }
        project.setName(request.name());
        project = projectRepo.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public void softDelete(Long id, Long userId) {
        Project project =getAccessibleProjectById(id,userId);
        if(!project.getOwner().getId().equals(userId)){
            throw new RuntimeException("You can't delete this project");
        }
        project.setDeletedAt(Instant.now());
        projectRepo.save(project);
    }

    public Project getAccessibleProjectById(Long id, Long userId) {
        return projectRepo.findAccessibleProjectById(id,userId).orElseThrow();
    }
}
