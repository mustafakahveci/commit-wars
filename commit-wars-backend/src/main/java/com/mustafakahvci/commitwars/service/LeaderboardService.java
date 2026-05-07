package com.mustafakahvci.commitwars.service;

import com.mustafakahvci.commitwars.dto.LeaderboardEntryResponse;
import com.mustafakahvci.commitwars.repository.GitHubActivityRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class LeaderboardService {

    private final GitHubActivityRepository gitHubActivityRepository;

    public LeaderboardService(GitHubActivityRepository gitHubActivityRepository) {
        this.gitHubActivityRepository = gitHubActivityRepository;
    }

    public List<LeaderboardEntryResponse> getWeeklyLeaderboard() {
        OffsetDateTime sevenDaysAgo = OffsetDateTime.now().minusDays(7);
        return gitHubActivityRepository.findPushLeaderboardSince(sevenDaysAgo);
    }

    public List<LeaderboardEntryResponse> getMonthlyLeaderboard() {
        OffsetDateTime thirtyDaysAgo = OffsetDateTime.now().minusDays(30);
        return gitHubActivityRepository.findPushLeaderboardSince(thirtyDaysAgo);
    }
}