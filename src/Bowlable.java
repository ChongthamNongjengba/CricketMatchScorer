public interface Bowlable {
    void recordDelivery(int runs, boolean isLegal, boolean isWicket);
    double getEconomyRate();
    int getRunsConceded();
    int getBallsBowled();
}