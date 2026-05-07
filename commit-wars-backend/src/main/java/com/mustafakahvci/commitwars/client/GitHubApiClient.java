package com.mustafakahvci.commitwars.client;

import com.mustafakahvci.commitwars.model.GitHubEvent;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class GitHubApiClient {

    private final RestClient restClient;

    public GitHubApiClient(RestClient.Builder restClientBuilder) {

        this.restClient = restClientBuilder
                .baseUrl("https://api.github.com")
                .defaultHeader("Accept", "application/vnd.github+json")
                .build();
    }

    public List<GitHubEvent> fetchUserEvents(String githubUsername) {

        return restClient.get()
                .uri("/users/{username}/events", githubUsername)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}