package com.pojects.lovable_clone.controller;

import com.pojects.lovable_clone.dto.project.FileContentResponse;
import com.pojects.lovable_clone.dto.project.FileNode;
import com.pojects.lovable_clone.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class FileController {
    private final FileService fileservice;

    @GetMapping
    public ResponseEntity<List<FileNode>> getFileTree(@PathVariable Long projectId){
        Long userId= 1L;
        return ResponseEntity.ok(fileservice.getFileTree(projectId,userId));
    }

    @GetMapping("/{*path}")
    public ResponseEntity<FileContentResponse> getFile(
            @PathVariable Long projectId,
            @PathVariable String path
    ){
        long userId =1L;
        return ResponseEntity.ok(fileservice.getFileContent(projectId,path,userId));
    }


}
