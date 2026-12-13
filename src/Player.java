public abstract class Player implements Scorable {
    private static int idCounter = 1;

    private int playerId;
    private String name;
    private int runsScored;
    private int ballsFaced;
    private int wicketsTaken;
    private boolean isOut;

    public Player(String name) {
        this.playerId = idCounter++;
        this.name = name;
        this.runsScored = 0;
        this.ballsFaced = 0;
        this.wicketsTaken = 0;
        this.isOut = false;
    }

    public abstract String getRole();

    @Override
    public void addRuns(int runs) {
        this.runsScored += runs;
        this.ballsFaced++;
    }

    @Override
    public int getRunsScored() {
        return runsScored;
    }

    @Override
    public double getStrikeRate() {
        if (ballsFaced == 0) {
            return 0.0;
        }
        return ((double) runsScored / ballsFaced) * 100;
    }

    public void addWicket() {
        this.wicketsTaken++;
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getName() {
        return name;
    }

    public int getBallsFaced() {
        return ballsFaced;
    }

    public int getWicketsTaken() {
        return wicketsTaken;
    }

    public boolean isOut() {
        return isOut;
    }

    public void setOut(boolean out) {
        this.isOut = out;
    }

    @Override
    public String toString() {
        return "[" + playerId + "] " + name + " (" + getRole() + ") - "
                + runsScored + " (" + ballsFaced + ")";
    }
}