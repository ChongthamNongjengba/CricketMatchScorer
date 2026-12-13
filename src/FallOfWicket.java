public class FallOfWicket {
    private int wicketNumber;
    private int scoreAtFall;
    private String overNumber;
    private String dismissedPlayerName;
    private String dismissalType;
    private String bowlerName;

    public FallOfWicket(int wicketNumber, int scoreAtFall, String overNumber, String dismissedPlayerName, String dismissalType, String bowlerName) {
        this.wicketNumber = wicketNumber;
        this.scoreAtFall = scoreAtFall;
        this.overNumber = overNumber;
        this.dismissedPlayerName = dismissedPlayerName;
        this.dismissalType = dismissalType;
        this.bowlerName = bowlerName;
    }

    public FallOfWicket(int wicketNumber, int scoreAtFall, String overNumber, String dismissedPlayerName, WicketType wicketType, String bowlerName) {
        this(wicketNumber, scoreAtFall, overNumber, dismissedPlayerName, wicketType != null ? String.valueOf(wicketType) : "OUT", bowlerName);
    }

    public int getWicketNumber() {
        return wicketNumber;
    }

    public int getScoreAtFall() {
        return scoreAtFall;
    }

    public String getOverNumber() {
        return overNumber;
    }

    public String getDismissedPlayerName() {
        return dismissedPlayerName;
    }

    public String getDismissalType() {
        return dismissalType;
    }

    public String getBowlerName() {
        return bowlerName;
    }

    @Override
    public String toString() {
        return wicketNumber + "-" + scoreAtFall + " (" + dismissedPlayerName + ", " + overNumber + " ov) - " + dismissalType + " b " + bowlerName;
    }
}