public class TeamFullException extends Exception {
    public TeamFullException() {
        super("Team has reached the maximum allowed number of players.");
    }

    public TeamFullException(String message) {
        super(message);
    }

    public TeamFullException(String teamName, int maxPlayers) {
        super("Cannot add player: " + teamName + " already has the maximum of " + maxPlayers + " players.");
    }
}