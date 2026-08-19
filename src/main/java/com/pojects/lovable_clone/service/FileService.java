package com.pojects.lovable_clone.service;

import com.pojects.lovable_clone.dto.project.FileContentResponse;
import com.pojects.lovable_clone.dto.project.FileNode;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTree(Long projectId, Long userId);

    FileContentResponse getFileContent(Long projectId, String path, long userId);
}
