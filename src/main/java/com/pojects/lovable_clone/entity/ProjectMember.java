package com.pojects.lovable_clone.entity;

import com.pojects.lovable_clone.enums.ProjectRole;

import java.time.Instant;

public class ProjectMember {

    ProjectMemberId id;
    Project project;
    User user;
    ProjectRole projectRole;

    Instant invitedAt;
    Instant acceptedAt;


}
