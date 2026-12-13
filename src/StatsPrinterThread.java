public class StatsPrinterThread extends Thread {
    private Match match;
    private int delayMillis;

    public StatsPrinterThread(Match match) {
        this(match, 500);
    }

    public StatsPrinterThread(Match match, int delayMillis) {
        this.match = match;
        this.delayMillis = delayMillis;
    }

    @Override
    public void run() {
        if (match == null) {
            return;
        }

        try {
            if (delayMillis > 0) {
                Thread.sleep(delayMillis);
            }

            System.out.println("\n[StatsPrinterThread] Generating Final Match Report...");
            if (match.getFirstInnings() != null) {
                Scoreboard.printFullScorecard(match.getFirstInnings(), match.getTotalOvers());
            }
            if (match.getSecondInnings() != null) {
                Scoreboard.printFullScorecard(match.getSecondInnings(), match.getTotalOvers());
            }

            MatchSummary summary = new MatchSummary(match);
            System.out.println("\n" + summary.generateReport());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[StatsPrinterThread] Report generation interrupted.");
        }
    }
}