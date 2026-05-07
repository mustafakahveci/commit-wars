package com.mustafakahvci.commitwars.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubEvent {

    private String id;
    private String type;
    private GitHubRepo repo;
    private GitHubPayload payload;

    @JsonProperty("created_at")
    private String createdAt;
}