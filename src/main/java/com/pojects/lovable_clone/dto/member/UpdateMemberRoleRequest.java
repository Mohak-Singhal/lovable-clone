package com.pojects.lovable_clone.dto.member;

import com.pojects.lovable_clone.enums.ProjectRole;

public record UpdateMemberRoleRequest (
        ProjectRole role

) {
}
