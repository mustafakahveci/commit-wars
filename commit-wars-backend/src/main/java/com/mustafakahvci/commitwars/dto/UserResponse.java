package com.mustafakahvci.commitwars.dto;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String username,
        String githubUsername,
        LocalDateTime createdAt
) {
}