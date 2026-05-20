package com.gaurav.projects.lovableclone.mapper;

import com.gaurav.projects.lovableclone.dto.project.FileNode;
import com.gaurav.projects.lovableclone.entity.ProjectFile;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectFileMapper {
    List<FileNode> toListOfFileNode(List<ProjectFile> projectFileList);
}
