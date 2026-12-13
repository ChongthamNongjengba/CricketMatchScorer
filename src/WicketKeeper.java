public class WicketKeeper extends Batsman {
    private int catches;
    private int stumpings;

    public WicketKeeper(String name, String battingStyle) {
        super(name, battingStyle);
        this.catches = 0;
        this.stumpings = 0;
    }

    @Override
    public String getRole() {
        return "Wicket-Keeper";
    }

    public void addCatch() {
        this.catches++;
    }

    public void addStumping() {
        this.stumpings++;
    }

    public int getCatches() {
        return catches;
    }

    public int getStumpings() {
        return stumpings;
    }

    public int getTotalDismissals() {
        return catches + stumpings;
    }
}