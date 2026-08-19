package com.pojects.lovable_clone.dto.member;

import com.pojects.lovable_clone.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
         ProjectRole role
) {
}
