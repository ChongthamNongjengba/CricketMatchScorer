import java.util.Random;

public class Toss {
    private String team1Name;
    private String team2Name;
    private String call;
    private String coinResult;
    private String winnerTeamName;
    private String decision;

    public Toss(String team1Name, String team2Name) {
        this.team1Name = team1Name;
        this.team2Name = team2Name;
    }

    public String conductToss(String callingTeam, String call) throws InvalidInputException {
        if (call == null || (!call.equalsIgnoreCase("HEADS") && !call.equalsIgnoreCase("TAILS"))) {
            throw new InvalidInputException("Toss Call", String.valueOf(call));
        }
        this.call = call.toUpperCase();
        Random random = new Random();
        this.coinResult = random.nextBoolean() ? "HEADS" : "TAILS";

        if (this.call.equals(this.coinResult)) {
            this.winnerTeamName = callingTeam;
        } else {
            this.winnerTeamName = callingTeam.equalsIgnoreCase(team1Name) ? team2Name : team1Name;
        }
        return this.winnerTeamName;
    }

    public void setDecision(String decision) throws InvalidInputException {
        if (decision == null || (!decision.equalsIgnoreCase("BAT") && !decision.equalsIgnoreCase("BOWL"))) {
            throw new InvalidInputException("Toss Decision", String.valueOf(decision));
        }
        this.decision = decision.toUpperCase();
    }

    public String getTeam1Name() {
        return team1Name;
    }

    public String getTeam2Name() {
        return team2Name;
    }

    public String getCall() {
        return call;
    }

    public String getCoinResult() {
        return coinResult;
    }

    public String getWinnerTeamName() {
        return winnerTeamName;
    }

    public String getDecision() {
        return decision;
    }

    public String getBattingFirstTeam() {
        if (winnerTeamName == null || decision == null) {
            return null;
        }
        if (decision.equals("BAT")) {
            return winnerTeamName;
        }
        return winnerTeamName.equalsIgnoreCase(team1Name) ? team2Name : team1Name;
    }

    @Override
    public String toString() {
        return winnerTeamName + " won the toss and elected to " + decision + " first.";
    }
}