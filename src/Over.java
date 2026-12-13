import java.util.ArrayList;

public class Over {
    private int overNumber;
    private Bowlable bowler;
    private ArrayList<Ball> balls;
    private int legalBalls;
    private int totalRuns;
    private int wickets;

    public Over(int overNumber, Bowlable bowler) {
        this.overNumber = overNumber;
        this.bowler = bowler;
        this.balls = new ArrayList<>();
        this.legalBalls = 0;
        this.totalRuns = 0;
        this.wickets = 0;
    }

    public void addBall(Ball ball) throws InvalidOverException {
        if (isCompleted()) {
            throw new InvalidOverException("Over " + overNumber + " is already completed.");
        }
        balls.add(ball);
        totalRuns += ball.getRuns();
        if (ball.isLegalDelivery()) {
            legalBalls++;
        }
        if (ball.isWicket()) {
            wickets++;
        }
        if (bowler != null) {
            boolean bowlerWicket = ball.isWicket() && ball.getWicketType().isBowlerCredit();
            bowler.recordDelivery(ball.getRuns(), ball.isLegalDelivery(), bowlerWicket);
        }
    }

    public boolean isCompleted() {
        return legalBalls >= 6;
    }

    public boolean isMaiden() {
        return isCompleted() && totalRuns == 0;
    }

    public int getOverNumber() {
        return overNumber;
    }

    public Bowlable getBowler() {
        return bowler;
    }

    public ArrayList<Ball> getBalls() {
        return balls;
    }

    public int getLegalBalls() {
        return legalBalls;
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public int getWickets() {
        return wickets;
    }

    @Override
    public String toString() {
        return "Over " + overNumber + ": " + balls + " (" + totalRuns + " runs, " + wickets + " wkts)";
    }
}