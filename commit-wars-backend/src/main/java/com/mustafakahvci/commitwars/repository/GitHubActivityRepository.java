package com.mustafakahvci.commitwars.repository;

import com.mustafakahvci.commitwars.dto.LeaderboardEntryResponse;
import com.mustafakahvci.commitwars.model.GitHubActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.OffsetDateTime;
import java.util.List;

public interface GitHubActivityRepository extends JpaRepository<GitHubActivity, Long> {

    boolean existsByGithubEventId(String githubEventId);

    @Query("""
            SELECT new com.mustafakahvci.commitwars.dto.LeaderboardEntryResponse(
                u.id,
                u.username,
                u.githubUsername,
                COUNT(a.id)
            )
            FROM GitHubActivity a
            JOIN a.user u
            WHERE a.eventType = 'PushEvent'
              AND a.createdAt >= :startDate
            GROUP BY u.id, u.username, u.githubUsername
            ORDER BY COUNT(a.id) DESC
            """)
    List<LeaderboardEntryResponse> findPushLeaderboardSince(OffsetDateTime startDate);

}