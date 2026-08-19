package com.pojects.lovable_clone.service;

import com.pojects.lovable_clone.dto.auth.UserProfileResponse;

public interface UserService  {
    UserProfileResponse getProfile(Long userId);
}
