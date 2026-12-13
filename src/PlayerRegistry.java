import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlayerRegistry {
    private List<Player> players;
    private Map<String, Player> playersById;

    public PlayerRegistry() {
        this.players = new ArrayList<>();
        this.playersById = new HashMap<>();
    }

    public boolean registerPlayer(Player player) {
        if (player == null) {
            return false;
        }
        String key = String.valueOf(player.getPlayerId());
        if (playersById.containsKey(key)) {
            return false;
        }
        players.add(player);
        playersById.put(key, player);
        return true;
    }

    public Player findById(String playerId) {
        if (playerId == null) {
            return null;
        }
        return playersById.get(playerId);
    }

    public Player findByName(String name) {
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

    public List<Player> getPlayersByRole(String role) {
        List<Player> result = new ArrayList<>();
        if (role == null) {
            return result;
        }
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            if (p.getRole().equalsIgnoreCase(role.trim())) {
                result.add(p);
            }
        }
        return result;
    }

    public boolean removePlayerById(String playerId) {
        Player removed = playersById.remove(playerId);
        if (removed != null) {
            players.remove(removed);
            return true;
        }
        return false;
    }

    public List<Player> getAllPlayers() {
        return new ArrayList<>(players);
    }

    public int getTotalRegisteredCount() {
        return players.size();
    }
}