import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PlayerDAO {

    public boolean savePlayer(Player player, String teamName) {
        String sql = "INSERT INTO players (name, role, team_name, runs_scored, wickets_taken) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, player.getName());
            ps.setString(2, player.getRole());
            ps.setString(3, teamName);
            ps.setInt(4, player.getRunsScored());
            ps.setInt(5, player.getWicketsTaken());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error saving player: " + e.getMessage());
            return false;
        }
    }

    public boolean updatePlayerStats(String name, int runs, int wickets) {
        String sql = "UPDATE players SET runs_scored = ?, wickets_taken = ? WHERE name = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, runs);
            ps.setInt(2, wickets);
            ps.setString(3, name);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating player: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<String> getAllPlayersFromDB() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT player_id, name, role, team_name, runs_scored, wickets_taken FROM players";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String row = "[" + rs.getInt("player_id") + "] "
                        + rs.getString("name") + " (" + rs.getString("role") + ") - "
                        + rs.getString("team_name") + " | Runs: "
                        + rs.getInt("runs_scored") + ", Wickets: " + rs.getInt("wickets_taken");
                list.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Error reading players: " + e.getMessage());
        }
        return list;
    }
}