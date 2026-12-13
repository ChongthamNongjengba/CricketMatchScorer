public class Umpire {
    private String name;
    private String role;
    private int matchesOfficiated;

    public Umpire(String name, String role, int matchesOfficiated) {
        this.name = name;
        this.role = role;
        this.matchesOfficiated = matchesOfficiated;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getMatchesOfficiated() {
        return matchesOfficiated;
    }

    public void addMatchOfficiated() {
        this.matchesOfficiated++;
    }

    @Override
    public String toString() {
        return name + " (" + role + ", Matches: " + matchesOfficiated + ")";
    }
}