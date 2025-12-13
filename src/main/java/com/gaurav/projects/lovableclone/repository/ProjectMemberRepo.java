package com.gaurav.projects.lovableclone.repository;

import com.gaurav.projects.lovableclone.entity.ProjectMember;
import com.gaurav.projects.lovableclone.entity.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectMemberRepo extends JpaRepository<ProjectMember, ProjectMemberId> {
    List<ProjectMember> findByIdProjectId(Long projectId);
}
