package com.pojects.lovable_clone.dto.auth;

public record UserProfileResponse(
        Long id,
        String email,
        String url,
        String avatarUrl

) {
}
