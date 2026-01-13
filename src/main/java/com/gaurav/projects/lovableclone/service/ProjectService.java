package com.gaurav.projects.lovableclone.service;

import com.gaurav.projects.lovableclone.dto.project.ProjectRequest;
import com.gaurav.projects.lovableclone.dto.project.ProjectResponse;
import com.gaurav.projects.lovableclone.dto.project.ProjectSummaryResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface ProjectService {
     List<ProjectSummaryResponse> getUserProjects();

     ProjectResponse getUserProjectById(Long id);

     ProjectResponse createProject(ProjectRequest request);

     ProjectResponse updateProject(Long id, ProjectRequest request);

    void softDelete(Long id);
}
