package com.gaurav.projects.lovableclone.enums;

import com.gaurav.projects.lovableclone.entity.Project;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Set;

import static com.gaurav.projects.lovableclone.enums.ProjectPermission.*;

@RequiredArgsConstructor
@Getter
public enum ProjectRole {
   EDITOR(Set.of(EDIT,VIEW,DELETE,VIEW_MEMBERS)),
    VIEWER(Set.of(VIEW, VIEW_MEMBERS)),
    OWNER(Set.of(EDIT,VIEW,DELETE,MANAGE_MEMBERS,VIEW_MEMBERS));

    ProjectRole(ProjectPermission... permissions) {
        this.permissions = Set.of(permissions);
    }

    private final Set<ProjectPermission> permissions;
}
