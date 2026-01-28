package com.gaurav.projects.lovableclone.security;

import com.gaurav.projects.lovableclone.enums.ProjectPermission;
import com.gaurav.projects.lovableclone.enums.ProjectRole;
import com.gaurav.projects.lovableclone.repository.ProjectMemberRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("security")
@RequiredArgsConstructor
public class SecurityExpressions {
    private final ProjectMemberRepo projectMemberRepo;
    private final AuthUtil authUtil;
    private boolean hasPermission(Long projectId, ProjectPermission projectPermission){
        Long userId = authUtil.currentUserId();
        return projectMemberRepo.findRoleByProjectIdAndUserId(projectId,userId)
                .map(role -> role.getPermissions().contains(projectPermission))
                .orElse(false);
    }


    public boolean canViewProject(Long projectId){
       return hasPermission(projectId,ProjectPermission.VIEW);
    }

    public boolean canEditProject(Long projectId){
        return hasPermission(projectId,ProjectPermission.EDIT);
    }

    public boolean canDeleteProject(Long projectId){
        return hasPermission(projectId,ProjectPermission.DELETE);
    }

    public boolean canViewMembers(Long projectId){
        return hasPermission(projectId,ProjectPermission.VIEW_MEMBERS);
    }
    public boolean canManageMembers(Long projectId){
        return hasPermission(projectId,ProjectPermission.MANAGE_MEMBERS);
    }


}
