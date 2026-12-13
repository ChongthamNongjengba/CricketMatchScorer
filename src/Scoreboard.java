import java.util.List;

public class Scoreboard {
    public static String formatScoreBanner(Innings innings, int maxOvers) {
        if (innings == null) {
            return "No innings data available.";
        }

        String teamName = innings.getBattingTeam().getTeamName();
        int runs = innings.getTotalRuns();
        int wickets = innings.getTotalWickets();
        String overs = innings.getOversFormatted();
        double crr = StatsCalculator.calculateRunRate(runs, innings.getTotalLegalBalls());

        StringBuilder sb = new StringBuilder();
        sb.append("==================================================\n");
        sb.append(String.format("%s: %d/%d (%s / %d overs)\n", teamName, runs, wickets, overs, maxOvers));
        sb.append(String.format("Extras: %d | Current Run Rate: %.2f\n", innings.getTotalExtras(), crr));

        int target = innings.getTargetScore();
        if (target > 0) {
            int runsNeeded = target - runs;
            int ballsRemaining = (maxOvers * 6) - innings.getTotalLegalBalls();
            if (runsNeeded > 0 && ballsRemaining > 0) {
                double rrr = StatsCalculator.calculateRequiredRunRate(target, runs, ballsRemaining);
                sb.append(String.format("Target: %d | Need %d runs in %d balls (RRR: %.2f)\n", target, runsNeeded, ballsRemaining, rrr));
            }
        }
        sb.append("==================================================");
        return sb.toString();
    }

    public static String formatBattingCard(Innings innings) {
        if (innings == null || innings.getBattingTeam() == null) {
            return "No batting data available.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("BATTING SCORECARD - ").append(innings.getBattingTeam().getTeamName()).append("\n");
        sb.append(String.format("%-20s %-14s %6s %6s %8s %10s\n", "Player", "Role", "Runs", "Balls", "SR", "Status"));
        sb.append("--------------------------------------------------------------------\n");

        List<Player> players = innings.getBattingTeam().getPlayers();
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            String status = p.isOut() ? "OUT" : "NOT OUT";
            sb.append(String.format("%-20s %-14s %6d %6d %8.2f %10s\n",
                    p.getName(), p.getRole(), p.getRunsScored(), p.getBallsFaced(), p.getStrikeRate(), status));
        }
        sb.append("--------------------------------------------------------------------\n");
        sb.append(String.format("Total: %d/%d (%s overs, Extras: %d)",
                innings.getTotalRuns(), innings.getTotalWickets(), innings.getOversFormatted(), innings.getTotalExtras()));
        return sb.toString();
    }

    public static String formatBowlingCard(Innings innings) {
        if (innings == null || innings.getBowlingTeam() == null) {
            return "No bowling data available.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("BOWLING SCORECARD - ").append(innings.getBowlingTeam().getTeamName()).append("\n");
        sb.append(String.format("%-20s %8s %8s %8s %8s\n", "Bowler", "Overs", "Runs", "Wickets", "Econ"));
        sb.append("--------------------------------------------------------\n");

        List<Player> players = innings.getBowlingTeam().getPlayers();
        boolean foundBowler = false;
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            if (p instanceof Bowler) {
                Bowler b = (Bowler) p;
                if (b.getBallsBowled() > 0) {
                    foundBowler = true;
                    String overs = StatsCalculator.formatOvers(b.getBallsBowled());
                    double econ = StatsCalculator.calculateEconomyRate(b.getRunsConceded(), b.getBallsBowled());
                    sb.append(String.format("%-20s %8s %8d %8d %8.2f\n",
                            b.getName(), overs, b.getRunsConceded(), b.getWicketsTaken(), econ));
                }
            }
        }

        if (!foundBowler) {
            sb.append("No deliveries recorded yet.\n");
        }
        sb.append("--------------------------------------------------------");
        return sb.toString();
    }

    public static void printFullScorecard(Innings innings, int maxOvers) {
        System.out.println(formatScoreBanner(innings, maxOvers));
        System.out.println(formatBattingCard(innings));
        System.out.println(formatBowlingCard(innings));
    }
}