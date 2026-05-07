package com.mustafakahvci.commitwars.controller;

import com.mustafakahvci.commitwars.dto.CreateUserRequest;
import com.mustafakahvci.commitwars.dto.UserResponse;
import com.mustafakahvci.commitwars.model.GitHubEvent;
import com.mustafakahvci.commitwars.model.User;
import com.mustafakahvci.commitwars.service.GitHubActivityService;
import com.mustafakahvci.commitwars.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final GitHubActivityService gitHubActivityService;

    public UserController(
            UserService userService,
            GitHubActivityService gitHubActivityService
    ) {
        this.userService = userService;
        this.gitHubActivityService = gitHubActivityService;
    }

    @PostMapping
    public UserResponse createUser(@RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping("/{userId}/activities")
    public List<GitHubEvent> getUserActivities(@PathVariable Long userId) {
        return gitHubActivityService.getActivitiesByUserId(userId);
    }

    @PostMapping("/{userId}/sync-activities")
    public String syncUserActivities(@PathVariable Long userId) {
        int savedCount = gitHubActivityService.syncActivitiesByUserId(userId);
        return savedCount + " new activities saved.";
    }
}