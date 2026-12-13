import java.util.ArrayList;

public class Team {
    public static final int MAX_PLAYERS = 11;

    private String name;
    private Coach coach;
    private ArrayList<Player> players;

    public Team(String name) {
        this.name = name;
        this.players = new ArrayList<>();
    }

    public void addPlayer(Player player) throws TeamFullException {
        if (players.size() >= MAX_PLAYERS) {
            throw new TeamFullException("Team " + name + " already has " + MAX_PLAYERS + " players.");
        }
        players.add(player);
    }

    public String getName() {
        return name;
    }

    public Coach getCoach() {
        return coach;
    }

    public void setCoach(Coach coach) {
        this.coach = coach;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public int getPlayerCount() {
        return players.size();
    }

    public int getTotalRuns() {
        int total = 0;
        for (Player p : players) {
            total += p.getRunsScored();
        }
        return total;
    }

    public int getTotalWickets() {
        int total = 0;
        for (Player p : players) {
            total += p.getWicketsTaken();
        }
        return total;
    }

    @Override
    public String toString() {
        String coachInfo = (coach != null) ? " | Coach: " + coach.getName() : "";
        return name + " (" + players.size() + " players)" + coachInfo;
    }
}