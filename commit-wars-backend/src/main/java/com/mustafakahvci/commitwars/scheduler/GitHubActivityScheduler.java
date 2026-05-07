package com.mustafakahvci.commitwars.scheduler;

import com.mustafakahvci.commitwars.service.GitHubActivityService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class GitHubActivityScheduler {

    private final GitHubActivityService gitHubActivityService;

    public GitHubActivityScheduler(GitHubActivityService gitHubActivityService) {
        this.gitHubActivityService = gitHubActivityService;
    }

    @Scheduled(fixedRate = 3600000)
    public void syncGitHubActivities() {
        try {
            int savedCount = gitHubActivityService.syncActivitiesForAllUsers();

            System.out.println(
                    "GitHub activity sync completed. New activities saved: " + savedCount
            );

        } catch (Exception e) {
            System.out.println(
                    "GitHub activity sync failed: " + e.getMessage()
            );
        }
    }
}