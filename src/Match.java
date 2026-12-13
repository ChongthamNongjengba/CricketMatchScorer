public class Match {
    private String matchId;
    private Team team1;
    private Team team2;
    private MatchFormat format;
    private int totalOvers;
    private Venue venue;
    private Umpire umpire;
    private Toss toss;
    private Innings firstInnings;
    private Innings secondInnings;
    private String result;
    private boolean completed;

    public Match(String matchId, Team team1, Team team2, MatchFormat format) {
        this.matchId = matchId;
        this.team1 = team1;
        this.team2 = team2;
        this.format = format;
        this.totalOvers = format != null ? format.getMaxOvers() : 20;
        this.result = "Match Not Completed";
        this.completed = false;
    }

    public Match(String matchId, Team team1, Team team2, int totalOvers) {
        this.matchId = matchId;
        this.team1 = team1;
        this.team2 = team2;
        this.format = MatchFormat.T20;
        this.totalOvers = totalOvers;
        this.result = "Match Not Completed";
        this.completed = false;
    }

    public void startFirstInnings(Team battingFirst, Team bowlingFirst) {
        this.firstInnings = new Innings(battingFirst, bowlingFirst, totalOvers);
    }

    public void startSecondInnings(Team battingSecond, Team bowlingSecond) {
        this.secondInnings = new Innings(battingSecond, bowlingSecond, totalOvers);
    }

    public int getTargetScore() {
        if (firstInnings == null) {
            return 0;
        }
        return firstInnings.getTotalRuns() + 1;
    }

    public String calculateResult() {
        if (firstInnings == null || secondInnings == null) {
            this.result = "Match Incomplete";
            return this.result;
        }

        int score1 = firstInnings.getTotalRuns();
        int score2 = secondInnings.getTotalRuns();
        String firstTeam = firstInnings.getBattingTeam().getTeamName();
        String secondTeam = secondInnings.getBattingTeam().getTeamName();

        if (score1 > score2) {
            int runDiff = score1 - score2;
            this.result = firstTeam + " won by " + runDiff + " runs";
        } else if (score2 > score1) {
            int maxWickets = secondInnings.getBattingTeam().getPlayerCount() - 1;
            if (maxWickets <= 0) {
                maxWickets = 10;
            }
            int wicketsLeft = maxWickets - secondInnings.getTotalWickets();
            if (wicketsLeft < 1) {
                wicketsLeft = 1;
            }
            this.result = secondTeam + " won by " + wicketsLeft + " wickets";
        } else {
            this.result = "Match Tied";
        }

        this.completed = true;
        return this.result;
    }

    public String getMatchId() {
        return matchId;
    }

    public Team getTeam1() {
        return team1;
    }

    public Team getTeam2() {
        return team2;
    }

    public MatchFormat getFormat() {
        return format;
    }

    public int getTotalOvers() {
        return totalOvers;
    }

    public Venue getVenue() {
        return venue;
    }

    public void setVenue(Venue venue) {
        this.venue = venue;
    }

    public Umpire getUmpire() {
        return umpire;
    }

    public void setUmpire(Umpire umpire) {
        this.umpire = umpire;
    }

    public Toss getToss() {
        return toss;
    }

    public void setToss(Toss toss) {
        this.toss = toss;
    }

    public Innings getFirstInnings() {
        return firstInnings;
    }

    public void setFirstInnings(Innings firstInnings) {
        this.firstInnings = firstInnings;
    }

    public Innings getSecondInnings() {
        return secondInnings;
    }

    public void setSecondInnings(Innings secondInnings) {
        this.secondInnings = secondInnings;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}