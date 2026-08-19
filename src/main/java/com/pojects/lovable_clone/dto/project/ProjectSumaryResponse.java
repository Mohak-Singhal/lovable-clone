package com.pojects.lovable_clone.dto.project;

import java.time.Instant;

public record ProjectSumaryResponse (
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt
){
}
