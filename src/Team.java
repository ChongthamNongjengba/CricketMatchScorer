import java.util.ArrayList;
import java.util.List;

public class Team {
    private static final int MAX_PLAYERS = 11;
    private String teamName;
    private List<Player> players;
    private Coach coach;

    public Team(String teamName) {
        this.teamName = teamName;
        this.players = new ArrayList<>();
    }

    public Team(String teamName, Coach coach) {
        this.teamName = teamName;
        this.players = new ArrayList<>();
        this.coach = coach;
    }

    public void addPlayer(Player player) throws TeamFullException {
        if (player == null) {
            return;
        }
        if (players.size() >= MAX_PLAYERS) {
            throw new TeamFullException(teamName, MAX_PLAYERS);
        }
        players.add(player);
    }

    public String getTeamName() {
        return teamName;
    }

    public String getName() {
        return teamName;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public int getPlayerCount() {
        return players.size();
    }

    public Coach getCoach() {
        return coach;
    }

    public void setCoach(Coach coach) {
        this.coach = coach;
    }

    public int getTotalRuns() {
        int total = 0;
        for (int i = 0; i < players.size(); i++) {
            total += players.get(i).getRunsScored();
        }
        return total;
    }

    public int getTotalWicketsLost() {
        int wickets = 0;
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).isOut()) {
                wickets++;
            }
        }
        return wickets;
    }

    public Player findPlayerByName(String name) {
        if (name == null) {
            return null;
        }
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            if (p.getName().equalsIgnoreCase(name.trim())) {
                return p;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return teamName + " (" + players.size() + " players)";
    }
}