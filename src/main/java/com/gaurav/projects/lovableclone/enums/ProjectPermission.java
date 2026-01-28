package com.gaurav.projects.lovableclone.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ProjectPermission {
    VIEW("project:view"),
    EDIT("project:edit"),
    DELETE("project:delet"),
    MANAGE_MEMBERS("project_members:members"),
    VIEW_MEMBERS("project_members:view");


    private final String value;

}
