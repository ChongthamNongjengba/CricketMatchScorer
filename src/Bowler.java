public class Bowler extends Player implements Bowlable {
    private String bowlingStyle;
    private int runsConceded;
    private int ballsBowled;

    public Bowler(String name, String bowlingStyle) {
        super(name);
        this.bowlingStyle = bowlingStyle;
        this.runsConceded = 0;
        this.ballsBowled = 0;
    }

    @Override
    public String getRole() {
        return "Bowler";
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

    public String getBowlingStyle() {
        return bowlingStyle;
    }

    @Override
    public int getRunsConceded() {
        return runsConceded;
    }

    @Override
    public int getBallsBowled() {
        return ballsBowled;
    }

    public String getOversBowled() {
        return (ballsBowled / 6) + "." + (ballsBowled % 6);
    }
}