import java.util.ArrayList;

public class Innings {
    private Team battingTeam;
    private Team bowlingTeam;
    private int maxOvers;
    private int totalRuns;
    private int totalWickets;
    private int totalExtras;
    private int totalLegalBalls;
    private int targetScore;
    private ArrayList<Over> overs;
    private ArrayList<Partnership> partnerships;
    private Over currentOver;
    private Partnership currentPartnership;
    private Player striker;
    private Player nonStriker;
    private int nextBatterIndex;

    public Innings(Team battingTeam, Team bowlingTeam, int maxOvers) {
        this.battingTeam = battingTeam;
        this.bowlingTeam = bowlingTeam;
        this.maxOvers = maxOvers;
        this.totalRuns = 0;
        this.totalWickets = 0;
        this.totalExtras = 0;
        this.totalLegalBalls = 0;
        this.targetScore = 0;
        this.overs = new ArrayList<>();
        this.partnerships = new ArrayList<>();

        if (battingTeam != null && battingTeam.getPlayerCount() >= 2) {
            this.striker = battingTeam.getPlayers().get(0);
            this.nonStriker = battingTeam.getPlayers().get(1);
            this.nextBatterIndex = 2;
            this.currentPartnership = new Partnership(striker, nonStriker);
        } else if (battingTeam != null && battingTeam.getPlayerCount() == 1) {
            this.striker = battingTeam.getPlayers().get(0);
            this.nextBatterIndex = 1;
        }
    }

    public void startNewOver(Bowlable bowler) {
        this.currentOver = new Over(overs.size() + 1, bowler);
        this.overs.add(currentOver);
    }

    public void recordBall(Ball ball) throws InvalidOverException {
        if (currentOver == null || currentOver.isCompleted()) {
            throw new InvalidOverException("Start a new over before recording a ball.");
        }

        currentOver.addBall(ball);
        totalRuns += ball.getRuns();

        if (ball.isExtra()) {
            totalExtras += ball.getRuns();
        } else if (striker != null) {
            striker.addRuns(ball.getRuns());
        }

        if (ball.isLegalDelivery()) {
            totalLegalBalls++;
        }

        if (currentPartnership != null) {
            currentPartnership.addDelivery(ball.getRuns(), ball.isLegalDelivery());
        }

        if (ball.isWicket()) {
            totalWickets++;
            if (striker != null) {
                striker.setOut(true);
            }
            if (currentPartnership != null) {
                partnerships.add(currentPartnership);
            }
            if (battingTeam != null && nextBatterIndex < battingTeam.getPlayerCount()) {
                striker = battingTeam.getPlayers().get(nextBatterIndex++);
                currentPartnership = new Partnership(striker, nonStriker);
            } else {
                striker = null;
                currentPartnership = null;
            }
        } else if (ball.getRuns() % 2 == 1) {
            swapStrike();
        }

        if (currentOver.isCompleted()) {
            swapStrike();
        }
    }

    public void swapStrike() {
        Player temp = striker;
        striker = nonStriker;
        nonStriker = temp;
    }

    public boolean isInningsOver() {
        int maxWickets = (battingTeam != null && battingTeam.getPlayerCount() > 1)
                ? battingTeam.getPlayerCount() - 1
                : 1;
        boolean allOut = totalWickets >= maxWickets;
        boolean oversDone = totalLegalBalls >= maxOvers * 6;
        boolean targetReached = targetScore > 0 && totalRuns >= targetScore;
        return allOut || oversDone || targetReached;
    }

    public String getOversFormatted() {
        return (totalLegalBalls / 6) + "." + (totalLegalBalls % 6);
    }

    public double getCurrentRunRate() {
        if (totalLegalBalls == 0) {
            return 0.0;
        }
        return (totalRuns * 6.0) / totalLegalBalls;
    }

    public Team getBattingTeam() {
        return battingTeam;
    }

    public Team getBowlingTeam() {
        return bowlingTeam;
    }

    public int getMaxOvers() {
        return maxOvers;
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public int getTotalWickets() {
        return totalWickets;
    }

    public int getTotalExtras() {
        return totalExtras;
    }

    public int getTotalLegalBalls() {
        return totalLegalBalls;
    }

    public int getTargetScore() {
        return targetScore;
    }

    public void setTargetScore(int targetScore) {
        this.targetScore = targetScore;
    }

    public ArrayList<Over> getOvers() {
        return overs;
    }

    public ArrayList<Partnership> getPartnerships() {
        return partnerships;
    }

    public Over getCurrentOver() {
        return currentOver;
    }

    public Partnership getCurrentPartnership() {
        return currentPartnership;
    }

    public Player getStriker() {
        return striker;
    }

    public Player getNonStriker() {
        return nonStriker;
    }

    public String getScoreSummary() {
        return totalRuns + "/" + totalWickets + " (" + getOversFormatted() + ")";
    }

    @Override
    public String toString() {
        String teamName = (battingTeam != null) ? battingTeam.getName() : "Unknown";
        return teamName + ": " + getScoreSummary();
    }
}