public class AllRounder extends Player implements Bowlable {
    private String battingStyle;
    private String bowlingStyle;
    private int fours;
    private int sixes;
    private int runsConceded;
    private int ballsBowled;

    public AllRounder(String name, String battingStyle, String bowlingStyle) {
        super(name);
        this.battingStyle = battingStyle;
        this.bowlingStyle = bowlingStyle;
        this.fours = 0;
        this.sixes = 0;
        this.runsConceded = 0;
        this.ballsBowled = 0;
    }

    @Override
    public String getRole() {
        return "All-Rounder";
    }

    @Override
    public void addRuns(int runs) {
        super.addRuns(runs);
        if (runs == 4) {
            fours++;
        } else if (runs == 6) {
            sixes++;
        }
    }

    @Override
    public void recordDelivery(int runs, boolean isLegal, boolean isWicket) {
        this.runsConceded += runs;
        if (isLegal) {
            this.ballsBowled++;
        }
        if (isWicket) {
            addWicket();
        }
    }

    @Override
    public double getEconomyRate() {
        if (ballsBowled == 0) {
            return 0.0;
        }
        return (runsConceded * 6.0) / ballsBowled;
    }

    public String getBattingStyle() {
        return battingStyle;
    }

    public String getBowlingStyle() {
        return bowlingStyle;
    }

    public int getFours() {
        return fours;
    }

    public int getSixes() {
        return sixes;
    }

    @Override
    public int getRunsConceded() {
        return runsConceded;
    }

    @Override
    public int getBallsBowled() {
        return ballsBowled;
    }
}