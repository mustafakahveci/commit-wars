package com.mustafakahvci.commitwars.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(
        name = "github_activities",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_github_event_id", columnNames = "github_event_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class GitHubActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "github_event_id", nullable = false, unique = true)
    private String githubEventId;

    @Column(name = "event_type", nullable = false)
    private String eventType;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}