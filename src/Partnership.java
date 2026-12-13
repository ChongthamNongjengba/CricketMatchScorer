public class Partnership {
    private Player batter1;
    private Player batter2;
    private int runs;
    private int balls;

    public Partnership(Player batter1, Player batter2) {
        this.batter1 = batter1;
        this.batter2 = batter2;
        this.runs = 0;
        this.balls = 0;
    }

    public void addDelivery(int runsScored, boolean isLegalDelivery) {
        this.runs += runsScored;
        if (isLegalDelivery) {
            this.balls++;
        }
    }

    public Player getBatter1() {
        return batter1;
    }

    public Player getBatter2() {
        return batter2;
    }

    public int getRuns() {
        return runs;
    }

    public int getBalls() {
        return balls;
    }

    public double getRunRate() {
        if (balls == 0) {
            return 0.0;
        }
        return (runs * 6.0) / balls;
    }

    @Override
    public String toString() {
        String name1 = (batter1 != null) ? batter1.getName() : "N/A";
        String name2 = (batter2 != null) ? batter2.getName() : "N/A";
        return name1 + " & " + name2 + " - " + runs + " runs (" + balls + " balls)";
    }
}