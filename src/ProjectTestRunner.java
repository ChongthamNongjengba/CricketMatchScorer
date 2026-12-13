public class ProjectTestRunner {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== RUNNING CRICKET PROJECT TESTS ===");
        testBatsmanAndStrikeRate();
        testWicketKeeperMultilevelInheritance();
        testAllRounderEconomy();
        testTeamFullException();
        testInvalidOverException();
        testPlayerValidator();
        testStatsCalculator();

        System.out.println("-------------------------------------");
        System.out.println("Passed: " + passed + " | Failed: " + failed);
        System.out.println("Database Connected: " + DBConnection.testConnection());
    }

    private static void check(String testName, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    private static void testBatsmanAndStrikeRate() {
        Batsman b = new Batsman("Virat", "Right-handed");
        b.addRuns(4);
        b.addRuns(6);
        check("Batsman runs and boundaries", b.getRunsScored() == 10 && b.getFours() == 1 && b.getSixes() == 1);
        check("Batsman strike rate", b.getStrikeRate() == 500.0);
    }

    private static void testWicketKeeperMultilevelInheritance() {
        WicketKeeper wk = new WicketKeeper("Dhoni", "Right-handed");
        wk.addRuns(6);
        wk.addCatch();
        wk.addStumping();
        check("WicketKeeper role and dismissals",
                wk.getRole().equals("Wicket-Keeper") && wk.getSixes() == 1 && wk.getTotalDismissals() == 2);
    }

    private static void testAllRounderEconomy() {
        AllRounder ar = new AllRounder("Hardik", "Right-handed", "Right-arm Fast");
        ar.recordDelivery(6, true, false);
        ar.recordDelivery(0, true, true);
        ar.recordDelivery(0, true, false);
        check("AllRounder economy and wicket", ar.getEconomyRate() == 12.0 && ar.getWicketsTaken() == 1);
    }

    private static void testTeamFullException() {
        Team team = new Team("TestTeam");
        boolean threwException = false;
        try {
            for (int i = 1; i <= 12; i++) {
                team.addPlayer(new Batsman("Player" + i, "Right-handed"));
            }
        } catch (TeamFullException e) {
            threwException = true;
        }
        check("TeamFullException triggered at 12th player", threwException && team.getPlayerCount() == 11);
    }

    private static void testInvalidOverException() {
        Bowler bowler = new Bowler("Bumrah", "Right-arm Fast");
        Over over = new Over(1, bowler);
        boolean threwException = false;
        try {
            for (int i = 0; i < 7; i++) {
                over.addBall(new Ball(1, false, false));
            }
        } catch (InvalidOverException e) {
            threwException = true;
        }
        check("InvalidOverException triggered on 7th legal ball", threwException && over.isCompleted());
    }

    private static void testPlayerValidator() {
        check("Valid name accepted", PlayerValidator.isValidName("Rohit Sharma"));
        check("Invalid name rejected", !PlayerValidator.isValidName("R1"));
        boolean threwException = false;
        try {
            PlayerValidator.parseRuns("9");
        } catch (IllegalArgumentException e) {
            threwException = true;
        }
        check("Runs above 6 rejected", threwException);
    }

    private static void testStatsCalculator() {
        double rr = StatsCalculator.calculateRunRate(12, 6);
        double rrr = StatsCalculator.calculateRequiredRunRate(20, 8, 6);
        check("Run rate and RRR calculation", rr == 12.0 && rrr == 12.0);
    }
}
