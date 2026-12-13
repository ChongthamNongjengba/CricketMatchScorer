public abstract class Player implements Scorable {
    private static int nextId = 1001;
    private int playerId;
    private String name;
    private int runsScored;
    private int ballsFaced;
    private int wicketsTaken;
    private boolean out;

    public Player(String name) {
        this.playerId = nextId++;
        this.name = name;
        this.runsScored = 0;
        this.ballsFaced = 0;
        this.wicketsTaken = 0;
        this.out = false;
    }

    public abstract String getRole();

    @Override
    public void addRuns(int runs) {
        if (runs >= 0) {
            this.runsScored += runs;
        }
        this.ballsFaced++;
    }

    public void addBallFaced() {
        this.ballsFaced++;
    }

    @Override
    public int getRunsScored() {
        return runsScored;
    }

    @Override
    public int getBallsFaced() {
        return ballsFaced;
    }

    @Override
    public double getStrikeRate() {
        if (ballsFaced == 0) {
            return 0.0;
        }
        return (runsScored * 100.0) / ballsFaced;
    }

    public void addWicket() {
        this.wicketsTaken++;
    }

    public int getWicketsTaken() {
        return wicketsTaken;
    }

    public int getBallsBowled() {
        return 0;
    }

    public double getEconomyRate() {
        return 0.0;
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isOut() {
        return out;
    }

    public void setOut(boolean out) {
        this.out = out;
    }

    @Override
    public String toString() {
        return name + " [" + getRole() + "] - Runs: " + runsScored + " (" + ballsFaced + "b), Wickets: " + wicketsTaken;
    }
}