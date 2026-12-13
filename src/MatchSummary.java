import java.util.ArrayList;
import java.util.List;

public class MatchSummary {
    private Match match;

    public MatchSummary(Match match) {
        this.match = match;
    }

    private List<Player> getAllMatchPlayers() {
        List<Player> allPlayers = new ArrayList<>();
        if (match.getTeam1() != null && match.getTeam1().getPlayers() != null) {
            allPlayers.addAll(match.getTeam1().getPlayers());
        }
        if (match.getTeam2() != null && match.getTeam2().getPlayers() != null) {
            allPlayers.addAll(match.getTeam2().getPlayers());
        }
        return allPlayers;
    }

    public Player getTopScorer() {
        List<Player> players = getAllMatchPlayers();
        Player top = null;
        for (int i = 0; i < players.size(); i++) {
            Player current = players.get(i);
            if (top == null || current.getRunsScored() > top.getRunsScored()) {
                top = current;
            }
        }
        return top;
    }

    public Player getBestBowler() {
        List<Player> players = getAllMatchPlayers();
        Player best = null;
        for (int i = 0; i < players.size(); i++) {
            Player current = players.get(i);
            if (current.getWicketsTaken() > 0) {
                if (best == null || current.getWicketsTaken() > best.getWicketsTaken()) {
                    best = current;
                }
            }
        }
        return best;
    }

    public Player getPlayerOfTheMatch() {
        List<Player> players = getAllMatchPlayers();
        Player mvp = null;
        int bestImpact = -1;

        for (int i = 0; i < players.size(); i++) {
            Player current = players.get(i);
            int impact = current.getRunsScored() + (current.getWicketsTaken() * 25);
            if (impact > bestImpact) {
                bestImpact = impact;
                mvp = current;
            }
        }
        return mvp;
    }

    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("==================================================\n");
        sb.append("                MATCH SUMMARY REPORT              \n");
        sb.append("==================================================\n");
        sb.append("Match ID : ").append(match.getMatchId()).append("\n");
        sb.append("Teams    : ").append(match.getTeam1().getTeamName())
          .append(" vs ").append(match.getTeam2().getTeamName()).append("\n");
        sb.append("Format   : ").append(match.getFormat().getFormatName())
          .append(" (").append(match.getTotalOvers()).append(" overs)\n");

        if (match.getVenue() != null) {
            sb.append("Venue    : ").append(match.getVenue().toString()).append("\n");
        }
        if (match.getToss() != null) {
            sb.append("Toss     : ").append(match.getToss().toString()).append("\n");
        }

        sb.append("--------------------------------------------------\n");
        if (match.getFirstInnings() != null) {
            Innings i1 = match.getFirstInnings();
            sb.append("1st Innings: ").append(i1.getBattingTeam().getTeamName())
              .append(" - ").append(i1.getTotalRuns()).append("/").append(i1.getTotalWickets())
              .append(" (").append(i1.getOversFormatted()).append(" ov)\n");
        }
        if (match.getSecondInnings() != null) {
            Innings i2 = match.getSecondInnings();
            sb.append("2nd Innings: ").append(i2.getBattingTeam().getTeamName())
              .append(" - ").append(i2.getTotalRuns()).append("/").append(i2.getTotalWickets())
              .append(" (").append(i2.getOversFormatted()).append(" ov)\n");
        }

        String resultText = match.isCompleted() ? match.getResult() : match.calculateResult();
        sb.append("Result   : ").append(resultText).append("\n");
        sb.append("--------------------------------------------------\n");

        Player topScorer = getTopScorer();
        if (topScorer != null) {
            sb.append("Top Scorer          : ").append(topScorer.getName())
              .append(" (").append(topScorer.getRunsScored()).append(" runs)\n");
        }

        Player bestBowler = getBestBowler();
        if (bestBowler != null) {
            sb.append("Best Bowler         : ").append(bestBowler.getName())
              .append(" (").append(bestBowler.getWicketsTaken()).append(" wickets)\n");
        }

        Player mvp = getPlayerOfTheMatch();
        if (mvp != null) {
            sb.append("Player of the Match : ").append(mvp.getName()).append("\n");
        }

        sb.append("==================================================");
        return sb.toString();
    }
}