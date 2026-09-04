package com.pojects.lovable_clone.mapper;

import com.pojects.lovable_clone.dto.project.ProjectResponse;
import com.pojects.lovable_clone.dto.project.ProjectSummaryResponse;
import com.pojects.lovable_clone.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    ProjectResponse toProjectResponse(Project project);
    @Mapping(source = "name",target = "projectName")
    @Mapping(target = "createdAt", dateFormat = "YYYY-MM-DD")
    ProjectSummaryResponse toProjectSummaryResponse(Project project);
    List<ProjectSummaryResponse> toListOfProjectSummaryResponse(List<Project> projects);

}