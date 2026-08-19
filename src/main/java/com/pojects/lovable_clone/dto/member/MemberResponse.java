package com.pojects.lovable_clone.dto.member;

import com.pojects.lovable_clone.enums.ProjectRole;

public record MemberResponse(
        Long userId,
        String name,
        String email,
        String avatarUrl,
        ProjectRole  role
) {
}
