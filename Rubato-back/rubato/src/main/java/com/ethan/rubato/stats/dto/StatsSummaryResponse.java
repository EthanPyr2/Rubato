package com.ethan.rubato.stats.dto;

public record StatsSummaryResponse(
        int currentStreak,
        int bestStreak,
        int weekMinutes,
        Integer weeklyGoalMinutes
) {
}
