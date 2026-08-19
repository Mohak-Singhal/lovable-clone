package com.pojects.lovable_clone.service;

import com.pojects.lovable_clone.dto.project.ProjectRequest;
import com.pojects.lovable_clone.dto.project.ProjectResponse;
import com.pojects.lovable_clone.dto.project.ProjectSumaryResponse;

import java.util.List;

public interface ProjectService {

    List<ProjectSumaryResponse> getUserProjects(Long userId);

    ProjectResponse getUserProjectsById(Long id, Long userId);

    ProjectResponse createProject(ProjectRequest request, Long userId);

    void softDelete(Long id, Long userId);
}
