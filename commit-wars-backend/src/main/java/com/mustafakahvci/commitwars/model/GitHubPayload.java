package com.mustafakahvci.commitwars.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubPayload {

    private String ref;

    @JsonProperty("ref_type")
    private String refType;
}