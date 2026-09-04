
package com.pojects.lovable_clone.service.impl;
import com.pojects.lovable_clone.dto.project.ProjectRequest;
import com.pojects.lovable_clone.dto.project.ProjectResponse;
import com.pojects.lovable_clone.entity.Project;
import com.pojects.lovable_clone.entity.User;
import com.pojects.lovable_clone.mapper.ProjectMapper;
import com.pojects.lovable_clone.repository.ProjectRepository;
import com.pojects.lovable_clone.repository.UserRepository;
import com.pojects.lovable_clone.service.ProjectService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.util.List;

import com.pojects.lovable_clone.dto.project.ProjectSummaryResponse;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@Transactional
public class ProjectServiceImpl implements ProjectService {

    ProjectRepository projectRepository;
    UserRepository userRepository;
    ProjectMapper projectMapper;

    @Override
    public ProjectResponse createProject(ProjectRequest request, Long userId) {

        User owner = userRepository.findById(userId).orElseThrow();

        Project project = Project.builder()
                .name(request.name())
                .owner(owner)
                .isPublic(false)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        project = projectRepository.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public List<ProjectSummaryResponse> getUserProjects(Long userId) {
//        return projectRepository.findAllAcessibleByUser(userId)
//                .stream()
//                .map(projectMapper::toProjectSummaryResponse)
//                .collect(Collectors.toList());
        var projects =projectRepository.findAllAcessibleByUser(userId);
        return projectMapper.toListOfProjectSummaryResponse(projects);
    }

    @Override
    public ProjectResponse getUserProjectsById(Long id, Long userId) {
        Project project =projectRepository.findAllAccessibleProjectById(id, userId).orElseThrow() ;
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public ProjectResponse updateProject(Long id, ProjectRequest request, Long userId) {
        Project project =projectRepository.findAllAccessibleProjectById(id, userId).orElseThrow() ;
        project.setName(request.name());

        project = projectRepository.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public void softDelete(Long id, Long userId) {
        Project project =getAccessibleProjectById(id,userId);

        if (!project.getOwner().getId().equals(userId)){
            throw new RuntimeException("You are not allowed to delete");
        }
        project.setDeletedAt(Instant.now());

    }

    //
    public Project  getAccessibleProjectById(Long projectId,Long userId){
        return projectRepository.findAllAccessibleProjectById(projectId,userId).orElseThrow();

    }

}
