public enum WicketType {
    NONE,
    BOWLED,
    CAUGHT,
    LBW,
    RUN_OUT,
    STUMPED;

    public boolean isBowlerCredit() {
        return this == BOWLED || this == CAUGHT || this == LBW || this == STUMPED;
    }
}