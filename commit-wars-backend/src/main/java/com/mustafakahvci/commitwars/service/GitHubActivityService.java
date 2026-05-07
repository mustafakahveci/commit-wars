package com.mustafakahvci.commitwars.service;

import com.mustafakahvci.commitwars.client.GitHubApiClient;
import com.mustafakahvci.commitwars.model.GitHubActivity;
import com.mustafakahvci.commitwars.model.GitHubEvent;
import com.mustafakahvci.commitwars.model.User;
import com.mustafakahvci.commitwars.repository.GitHubActivityRepository;
import com.mustafakahvci.commitwars.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class GitHubActivityService {

    private final GitHubApiClient gitHubApiClient;
    private final UserRepository userRepository;
    private final GitHubActivityRepository gitHubActivityRepository;

    public GitHubActivityService(
            GitHubApiClient gitHubApiClient,
            UserRepository userRepository,
            GitHubActivityRepository gitHubActivityRepository
    ) {
        this.gitHubApiClient = gitHubApiClient;
        this.userRepository = userRepository;
        this.gitHubActivityRepository = gitHubActivityRepository;
    }

    public List<GitHubEvent> getActivitiesByUserId(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found."));

        return gitHubApiClient.fetchUserEvents(user.getGithubUsername());
    }

    public int syncActivitiesByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found."));

        return saveNewActivitiesForUser(user);
    }

    public int syncActivitiesForAllUsers() {
        List<User> users = userRepository.findAll();

        int totalSavedCount = 0;

        for (User user : users) {
            totalSavedCount += saveNewActivitiesForUser(user);
        }

        return totalSavedCount;
    }

    private int saveNewActivitiesForUser(User user) {
        List<GitHubEvent> events =
                gitHubApiClient.fetchUserEvents(user.getGithubUsername());

        int savedCount = 0;

        for (GitHubEvent event : events) {

            if (gitHubActivityRepository.existsByGithubEventId(event.getId())) {
                continue;
            }

            GitHubActivity activity = new GitHubActivity();

            activity.setGithubEventId(event.getId());
            activity.setEventType(event.getType());
            activity.setCreatedAt(OffsetDateTime.parse(event.getCreatedAt()));
            activity.setUser(user);

            gitHubActivityRepository.save(activity);
            savedCount++;
        }

        return savedCount;
    }
}