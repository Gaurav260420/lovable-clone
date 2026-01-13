package com.gaurav.projects.lovableclone.repository;

import com.gaurav.projects.lovableclone.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepo extends JpaRepository<Project, Long> {
    @Query("""
            select p FROM Project  p
            where p.deletedAt IS NULL
            AND EXISTS (
                        SELECT 1 from ProjectMember pm
                                    where pm.id.userId = :userId
                                    AND pm.id.projectId= p.id
                        )
            order by p.updatedAt desc
            """)
    List<Project> findAllAccessibleByUser(@Param("userId") Long userId);
    @Query("""
        select p from Project p where p.id =:projectId and p.deletedAt is null
        and  EXISTS (
                        SELECT 1 from ProjectMember pm
                                    where pm.id.userId = :userId
                                    AND pm.id.projectId= p.id
                        )
""")
    Optional<Project> findAccessibleProjectById(@Param("projectId") Long projectId, @Param("userId") Long userId);
}
