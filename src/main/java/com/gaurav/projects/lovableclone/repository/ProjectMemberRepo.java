package com.gaurav.projects.lovableclone.repository;

import com.gaurav.projects.lovableclone.entity.ProjectMember;
import com.gaurav.projects.lovableclone.entity.ProjectMemberId;
import com.gaurav.projects.lovableclone.enums.ProjectRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProjectMemberRepo extends JpaRepository<ProjectMember, ProjectMemberId> {
    List<ProjectMember> findByIdProjectId(Long projectId);

    @Query(
            """
            select pm.projectRole from ProjectMember pm 
                        where pm.id.projectId = :projectId
                                    and pm.id.userId= :userId
            """
    )
    Optional<ProjectRole> findRoleByProjectIdAndUserId(@Param("projectId") Long projectId,@Param("userId") Long userId);

    @Query("""
            select count(pm) from ProjectMember pm
            where pm.id.userId = :userId and pm.projectRole= 'OWNER'

""")
    int countProjectOwnedByUser(@Param("userId") Long userId);

}
