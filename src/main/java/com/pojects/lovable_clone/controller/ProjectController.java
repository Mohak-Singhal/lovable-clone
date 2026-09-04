package com.pojects.lovable_clone.controller;

import com.pojects.lovable_clone.service.ProjectService;


import com.pojects.lovable_clone.dto.project.ProjectRequest;
import com.pojects.lovable_clone.dto.project.ProjectResponse;
import com.pojects.lovable_clone.dto.project.ProjectSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectservice;

    @GetMapping
    public ResponseEntity<List<ProjectSummaryResponse>> getMyProjects(){
        Long userId =1L;
        return ResponseEntity.ok(projectservice.getUserProjects(userId));

    }
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id){
        Long userId =1L;
        return ResponseEntity.ok(projectservice.getUserProjectsById(id,userId));

    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@RequestBody ProjectRequest request){
        Long userId = 1L;
        return  ResponseEntity.status(HttpStatus.CREATED).body(projectservice.createProject(request,userId));

    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id){
        Long userId =1L;
        projectservice.softDelete(id,userId);
        return ResponseEntity.noContent().build();
    }


}
