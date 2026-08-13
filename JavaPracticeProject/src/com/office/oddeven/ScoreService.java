package com.office.oddeven;

public class ScoreService {
    public static int getTotalScore(int[] scores) {
        int total = 0;
        if (scores != null) for (int score : scores) total += score;
        return total;
    }

	public static int getAverageScore(int[] scores) {
		return scores == null || scores.length == 0 ? 0 : getTotalScore(scores) / scores.length;
    }

}
