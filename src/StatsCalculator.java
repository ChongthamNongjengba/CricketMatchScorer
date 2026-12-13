public class StatsCalculator {
    public static double calculateStrikeRate(int runsScored, int ballsFaced) {
        if (ballsFaced <= 0) {
            return 0.0;
        }
        return (runsScored * 100.0) / ballsFaced;
    }

    public static double calculateEconomyRate(int runsConceded, int ballsBowled) {
        if (ballsBowled <= 0) {
            return 0.0;
        }
        double overs = ballsBowled / 6.0;
        return runsConceded / overs;
    }

    public static double calculateBattingAverage(int totalRuns, int timesOut) {
        if (timesOut <= 0) {
            return totalRuns;
        }
        return (double) totalRuns / timesOut;
    }

    public static double calculateBowlingAverage(int runsConceded, int wicketsTaken) {
        if (wicketsTaken <= 0) {
            return 0.0;
        }
        return (double) runsConceded / wicketsTaken;
    }

    public static double calculateRunRate(int totalRuns, int ballsBowled) {
        if (ballsBowled <= 0) {
            return 0.0;
        }
        return (totalRuns * 6.0) / ballsBowled;
    }

    public static double calculateRequiredRunRate(int targetRuns, int currentRuns, int ballsRemaining) {
        int runsNeeded = targetRuns - currentRuns;
        if (runsNeeded <= 0) {
            return 0.0;
        }
        if (ballsRemaining <= 0) {
            return 0.0;
        }
        return (runsNeeded * 6.0) / ballsRemaining;
    }

    public static String formatOvers(int legalBalls) {
        if (legalBalls < 0) {
            return "0.0";
        }
        int completedOvers = legalBalls / 6;
        int remainingBalls = legalBalls % 6;
        return completedOvers + "." + remainingBalls;
    }
}