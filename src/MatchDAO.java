import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MatchDAO {
    public void saveMatch(String team1, String team2, String team1Score, String team2Score, String resultText) throws DatabaseException {
        String sql = "INSERT INTO matches (team1, team2, team1_score, team2_score, result_text) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new DatabaseException("Database connection returned null.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, team1);
                ps.setString(2, team2);
                ps.setString(3, team1Score);
                ps.setString(4, team2Score);
                ps.setString(5, resultText);
                ps.executeUpdate();
            }
        } catch (DatabaseException e) {
            throw e;
        } catch (Exception e) {
            throw new DatabaseException("Failed to save match record: " + e.getMessage(), e);
        }
    }

    public void saveMatch(Match match) throws DatabaseException {
        if (match == null) {
            throw new DatabaseException("Cannot save a null match.");
        }

        String t1 = match.getTeam1().getTeamName();
        String t2 = match.getTeam2().getTeamName();
        String score1 = "0/0 (0.0)";
        String score2 = "0/0 (0.0)";

        if (match.getFirstInnings() != null) {
            Innings i1 = match.getFirstInnings();
            score1 = i1.getTotalRuns() + "/" + i1.getTotalWickets() + " (" + i1.getOversFormatted() + ")";
        }
        if (match.getSecondInnings() != null) {
            Innings i2 = match.getSecondInnings();
            score2 = i2.getTotalRuns() + "/" + i2.getTotalWickets() + " (" + i2.getOversFormatted() + ")";
        }

        saveMatch(t1, t2, score1, score2, match.getResult());
    }

    public List<String> getAllMatches() throws DatabaseException {
        List<String> records = new ArrayList<>();
        String sql = "SELECT match_id, team1, team2, team1_score, team2_score, result_text, played_at FROM matches ORDER BY match_id DESC";
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new DatabaseException("Database connection returned null.");
            }
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    String row = String.format("#%d | %s (%s) vs %s (%s) | %s | %s",
                            rs.getInt("match_id"),
                            rs.getString("team1"),
                            rs.getString("team1_score"),
                            rs.getString("team2"),
                            rs.getString("team2_score"),
                            rs.getString("result_text"),
                            String.valueOf(rs.getTimestamp("played_at")));
                    records.add(row);
                }
            }
        } catch (DatabaseException e) {
            throw e;
        } catch (Exception e) {
            throw new DatabaseException("Failed to fetch matches: " + e.getMessage(), e);
        }
        return records;
    }

    public String getMatchById(int matchId) throws DatabaseException {
        String sql = "SELECT match_id, team1, team2, team1_score, team2_score, result_text, played_at FROM matches WHERE match_id = ?";
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new DatabaseException("Database connection returned null.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, matchId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return String.format("#%d | %s (%s) vs %s (%s) | %s | %s",
                                rs.getInt("match_id"),
                                rs.getString("team1"),
                                rs.getString("team1_score"),
                                rs.getString("team2"),
                                rs.getString("team2_score"),
                                rs.getString("result_text"),
                                String.valueOf(rs.getTimestamp("played_at")));
                    }
                }
            }
        } catch (DatabaseException e) {
            throw e;
        } catch (Exception e) {
            throw new DatabaseException("Failed to fetch match #" + matchId + ": " + e.getMessage(), e);
        }
        return null;
    }

    public boolean deleteMatch(int matchId) throws DatabaseException {
        String sql = "DELETE FROM matches WHERE match_id = ?";
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new DatabaseException("Database connection returned null.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, matchId);
                return ps.executeUpdate() > 0;
            }
        } catch (DatabaseException e) {
            throw e;
        } catch (Exception e) {
            throw new DatabaseException("Failed to delete match #" + matchId + ": " + e.getMessage(), e);
        }
    }
}