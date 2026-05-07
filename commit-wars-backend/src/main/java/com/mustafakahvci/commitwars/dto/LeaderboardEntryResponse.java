package com.mustafakahvci.commitwars.dto;

public record LeaderboardEntryResponse(
        Long userId,
        String username,
        String githubUsername,
        long pushCount
) {
}