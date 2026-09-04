package com.pojects.lovable_clone.repository;

import com.pojects.lovable_clone.entity.ProjectMember;
import com.pojects.lovable_clone.entity.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember, ProjectMemberId> {

    List<ProjectMember> findByIdProjectId(long projectId);
}
