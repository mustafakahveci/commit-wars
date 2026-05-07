package com.mustafakahvci.commitwars.controller;

import com.mustafakahvci.commitwars.dto.LeaderboardEntryResponse;
import com.mustafakahvci.commitwars.service.LeaderboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaderboard")
public class LeaderboardController {

    private final LeaderboardService leaderboardService;

    public LeaderboardController(LeaderboardService leaderboardService) {
        this.leaderboardService = leaderboardService;
    }

    @GetMapping("/weekly")
    public List<LeaderboardEntryResponse> getWeeklyLeaderboard() {
        return leaderboardService.getWeeklyLeaderboard();
    }

    @GetMapping("/monthly")
    public List<LeaderboardEntryResponse> getMonthlyLeaderboard() {
        return leaderboardService.getMonthlyLeaderboard();
    }
}