public class Ball {
    private int runs;
    private ExtraType extraType;
    private WicketType wicketType;

    public Ball(int runs, boolean isExtra, boolean isWicket) {
        this.runs = runs;
        this.extraType = isExtra ? ExtraType.WIDE : ExtraType.NONE;
        this.wicketType = isWicket ? WicketType.BOWLED : WicketType.NONE;
    }

    public Ball(int runs, ExtraType extraType, WicketType wicketType) {
        this.runs = runs;
        this.extraType = (extraType != null) ? extraType : ExtraType.NONE;
        this.wicketType = (wicketType != null) ? wicketType : WicketType.NONE;
    }

    public int getRuns() {
        return runs;
    }

    public ExtraType getExtraType() {
        return extraType;
    }

    public WicketType getWicketType() {
        return wicketType;
    }

    public boolean isExtra() {
        return extraType != ExtraType.NONE;
    }

    public boolean isLegalDelivery() {
        return extraType.isLegalDelivery();
    }

    public boolean isWicket() {
        return wicketType != WicketType.NONE;
    }

    @Override
    public String toString() {
        if (isWicket()) {
            return "W (" + wicketType + ")";
        }
        if (isExtra()) {
            return runs + " (" + extraType + ")";
        }
        return String.valueOf(runs);
    }
}