public class MatchTimerThread extends Thread {
    private volatile boolean running;
    private int elapsedSeconds;

    public MatchTimerThread() {
        super("MatchTimerThread");
        this.running = false;
        this.elapsedSeconds = 0;
        setDaemon(true);
    }

    @Override
    public void run() {
        running = true;
        while (running) {
            try {
                Thread.sleep(1000);
                if (running) {
                    elapsedSeconds++;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void stopTimer() {
        running = false;
        this.interrupt();
    }

    public int getElapsedSeconds() {
        return elapsedSeconds;
    }

    public boolean isRunning() {
        return running;
    }

    public String getFormattedTime() {
        int minutes = elapsedSeconds / 60;
        int seconds = elapsedSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
