import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final String REPORT_FILE = "match_report.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PlayerRegistry registry = new PlayerRegistry();
        MatchDAO matchDAO = new MatchDAO();
        boolean running = true;

        while (running) {
            System.out.println("\n==================================================");
            System.out.println("            CRICKET MATCH SCORER MENU             ");
            System.out.println("==================================================");
            System.out.println("1. Start New Match");
            System.out.println("2. View Registered Players");
            System.out.println("3. Read Last Saved Match Report (File)");
            System.out.println("4. View Match History (MySQL Database)");
            System.out.println("5. Test MySQL Database Connection");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    runNewMatch(scanner, registry, matchDAO);
                    break;
                case "2":
                    showRegisteredPlayers(registry);
                    break;
                case "3":
                    readSavedReport();
                    break;
                case "4":
                    showDatabaseHistory(matchDAO);
                    break;
                case "5":
                    testDatabase();
                    break;
                case "6":
                    running = false;
                    System.out.println("Exiting Cricket Match Scorer.");
                    break;
                default:
                    System.out.println("Invalid option. Choose between 1 and 6.");
            }
        }

        scanner.close();
    }

    private static void runNewMatch(Scanner scanner, PlayerRegistry registry, MatchDAO matchDAO) {
        System.out.println("\n--- TEAM SETUP ---");
        System.out.println("1. Quick Demo Teams (India vs Australia)");
        System.out.println("2. Create Custom Teams");
        System.out.print("Choose option: ");
        String teamOption = scanner.nextLine().trim();

        Team team1;
        Team team2;

        if (teamOption.equals("2")) {
            team1 = createCustomTeam(scanner, "Team 1", registry);
            team2 = createCustomTeam(scanner, "Team 2", registry);
        } else {
            team1 = createDemoTeam("India",
                    new String[]{"Rohit Sharma", "Virat Kohli", "Suryakumar Yadav", "KL Rahul", "Hardik Pandya", "Jasprit Bumrah"},
                    registry);
            team2 = createDemoTeam("Australia",
                    new String[]{"Travis Head", "David Warner", "Steve Smith", "Josh Inglis", "Glenn Maxwell", "Pat Cummins"},
                    registry);
            System.out.println("Loaded demo squads: India vs Australia (6 players each).");
        }

        MatchFormat format = MatchFormat.T20;
        System.out.print("Enter match format (T10 / T20 / ODI / TEST) [default T20]: ");
        String formatInput = scanner.nextLine().trim();
        if (!formatInput.isEmpty()) {
            try {
                format = MatchFormat.fromString(formatInput);
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage() + " Using T20.");
            }
        }

        int totalOvers = 2;
        while (true) {
            System.out.print("Enter overs per innings (1 to " + format.getMaxOvers() + ") [default 2]: ");
            String oversInput = scanner.nextLine().trim();
            if (oversInput.isEmpty()) {
                totalOvers = 2;
                break;
            }
            try {
                int parsed = Integer.parseInt(oversInput);
                if (parsed <= 0 || parsed > format.getMaxOvers()) {
                    throw new InvalidOverException(parsed);
                }
                totalOvers = parsed;
                break;
            } catch (InvalidOverException e) {
                System.out.println(e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        String matchId = "M-" + (System.currentTimeMillis() % 100000);
        Match match = new Match(matchId, team1, team2, totalOvers);

        Toss toss = new Toss(team1.getTeamName(), team2.getTeamName());
        System.out.print("\n" + team1.getTeamName() + " calls (HEADS / TAILS) [default HEADS]: ");
        String call = scanner.nextLine().trim();
        if (call.isEmpty()) {
            call = "HEADS";
        }
        try {
            String winner = toss.conductToss(team1.getTeamName(), call);
            System.out.println("Coin result: " + toss.getCoinResult() + " -> " + winner + " won the toss!");
            System.out.print(winner + " chooses (BAT / BOWL) [default BAT]: ");
            String decision = scanner.nextLine().trim();
            if (decision.isEmpty()) {
                decision = "BAT";
            }
            toss.setDecision(decision);
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage() + " Defaulting toss to " + team1.getTeamName() + " batting first.");
            try {
                toss.conductToss(team1.getTeamName(), "HEADS");
                toss.setDecision("BAT");
            } catch (InvalidInputException ignored) {
            }
        }

        match.setToss(toss);
        System.out.println(toss.toString());

        Team battingFirst = toss.getBattingFirstTeam().equalsIgnoreCase(team1.getTeamName()) ? team1 : team2;
        Team bowlingFirst = battingFirst == team1 ? team2 : team1;

        System.out.println("\n================ FIRST INNINGS ================");
        match.startFirstInnings(battingFirst, bowlingFirst);
        playInnings(scanner, match.getFirstInnings(), totalOvers, 0);

        int target = match.getTargetScore();
        System.out.println("\nTarget for " + bowlingFirst.getTeamName() + ": " + target + " runs in " + totalOvers + " overs.");

        System.out.println("\n================ SECOND INNINGS ================");
        match.startSecondInnings(bowlingFirst, battingFirst);
        match.getSecondInnings().setTargetScore(target);
        playInnings(scanner, match.getSecondInnings(), totalOvers, target);

        String result = match.calculateResult();
        System.out.println("\nFINAL RESULT: " + result);

        StatsPrinterThread reportThread = new StatsPrinterThread(match, 300);
        reportThread.start();
        try {
            reportThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        MatchSummary summary = new MatchSummary(match);
        String reportText = summary.generateReport();
        try {
            MatchFileWriter.saveReport(REPORT_FILE, reportText);
            System.out.println("\nMatch report saved to " + REPORT_FILE);
        } catch (IOException e) {
            System.out.println("Could not write report file: " + e.getMessage());
        }

        System.out.print("Save match and players to MySQL database? (Y/N): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("Y")) {
            saveToDatabase(match, team1, team2, matchDAO);
        }
    }

    private static Team createDemoTeam(String teamName, String[] names, PlayerRegistry registry) {
        Team team = new Team(teamName);
        Player[] squad = new Player[]{
            new Batsman(names[0], "Right-Handed"),
            new Batsman(names[1], "Right-Handed"),
            new Batsman(names[2], "Right-Handed"),
            new WicketKeeper(names[3], "Right-Handed"),
            new AllRounder(names[4], "Right-Handed", "Right-Arm Medium"),
            new Bowler(names[5], "Right-Arm Fast")
        };

        for (int i = 0; i < squad.length; i++) {
            try {
                team.addPlayer(squad[i]);
                registry.registerPlayer(squad[i]);
            } catch (Exception e) {
                System.out.println("Error adding player: " + e.getMessage());
            }
        }
        return team;
    }

    private static Team createCustomTeam(Scanner scanner, String label, PlayerRegistry registry) {
        System.out.print("Enter " + label + " name: ");
        String teamName = scanner.nextLine().trim();
        if (teamName.isEmpty()) {
            teamName = label;
        }
        Team team = new Team(teamName);

        int count = 4;
        System.out.print("Number of players in " + teamName + " (minimum 3, recommended 5): ");
        try {
            int parsed = Integer.parseInt(scanner.nextLine().trim());
            if (parsed >= 3 && parsed <= 11) {
                count = parsed;
            }
        } catch (NumberFormatException ignored) {
        }

        for (int i = 1; i <= count; i++) {
            String playerName;
            while (true) {
                System.out.print("Player " + i + " name: ");
                playerName = scanner.nextLine().trim();
                if (PlayerValidator.isValidName(playerName)) {
                    break;
                }
                System.out.println("Invalid name. Use letters and spaces only.");
            }

            Player player;
            if (i == count) {
                player = new Bowler(playerName, "Right-Arm Fast");
                System.out.println("Assigned role: Bowler");
            } else if (i == count - 1) {
                player = new AllRounder(playerName, "Right-Handed", "Right-Arm Medium");
                System.out.println("Assigned role: All-Rounder");
            } else if (i == count - 2) {
                player = new WicketKeeper(playerName, "Right-Handed");
                System.out.println("Assigned role: Wicket-Keeper");
            } else {
                player = new Batsman(playerName, "Right-Handed");
                System.out.println("Assigned role: Batsman");
            }

            try {
                team.addPlayer(player);
                registry.registerPlayer(player);
            } catch (Exception e) {
                System.out.println("Could not add player: " + e.getMessage());
            }
        }

        return team;
    }

    private static void playInnings(Scanner scanner, Innings innings, int maxOvers, int target) {
        List<Bowlable> bowlers = getAvailableBowlers(innings.getBowlingTeam());
        if (bowlers.isEmpty()) {
            System.out.println("No bowlers available in " + innings.getBowlingTeam().getTeamName() + ".");
            return;
        }

        List<FallOfWicket> fallOfWickets = new ArrayList<>();
        Random random = new Random();
        boolean autoSimulate = false;

        System.out.print("Choose scoring mode (1 = Ball-by-Ball Manual, 2 = Auto-Simulate Innings): ");
        if (scanner.nextLine().trim().equals("2")) {
            autoSimulate = true;
        }

        int overIndex = 0;
        while (!innings.isInningsOver() && overIndex < maxOvers) {
            Bowlable currentBowler = bowlers.get(overIndex % bowlers.size());
            String bowlerName = ((Player) currentBowler).getName();

            innings.startNewOver(currentBowler);
            System.out.println("\n--- Over " + (overIndex + 1) + " | Bowler: " + bowlerName + " ---");

            int legalBallsInOver = 0;
            while (legalBallsInOver < 6 && !innings.isInningsOver()) {
                if (target > 0 && innings.getTotalRuns() >= target) {
                    break;
                }

                Player striker = innings.getStriker();
                String strikerName = striker != null ? striker.getName() : "Batsman";
                int runsBefore = striker != null ? striker.getRunsScored() : 0;
                int wicketsBefore = innings.getTotalWickets();
                int legalBefore = innings.getTotalLegalBalls();

                Ball ball = autoSimulate
                        ? generateRandomBall(random)
                        : readManualBall(scanner, overIndex + 1, legalBallsInOver + 1, strikerName);

                try {
                    innings.recordBall(ball);
                } catch (Exception e) {
                    System.out.println("Delivery error: " + e.getMessage());
                    break;
                }

                if (innings.getTotalLegalBalls() > legalBefore) {
                    legalBallsInOver++;
                }

                printBallCommentary(ball, strikerName, bowlerName, striker, runsBefore);

                if (innings.getTotalWickets() > wicketsBefore) {
                    WicketType wt = ball.isWicket() ? WicketType.BOWLED : WicketType.NONE;
                    FallOfWicket fow = new FallOfWicket(
                            innings.getTotalWickets(),
                            innings.getTotalRuns(),
                            innings.getOversFormatted(),
                            strikerName,
                            wt,
                            bowlerName
                    );
                    fallOfWickets.add(fow);
                    System.out.println("Fall of Wicket: " + fow.toString());
                }

                if (target > 0 && innings.getTotalRuns() >= target) {
                    System.out.println("Target chased down!");
                    break;
                }
            }

            System.out.println(Scoreboard.formatScoreBanner(innings, maxOvers));
            overIndex++;

            if (target > 0 && innings.getTotalRuns() >= target) {
                break;
            }
        }

        if (!fallOfWickets.isEmpty()) {
            System.out.println("\nFall of Wickets:");
            for (int i = 0; i < fallOfWickets.size(); i++) {
                System.out.println("  " + fallOfWickets.get(i).toString());
            }
        }
    }

    private static List<Bowlable> getAvailableBowlers(Team bowlingTeam) {
        List<Bowlable> bowlers = new ArrayList<>();
        List<Player> players = bowlingTeam.getPlayers();
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            if (p instanceof Bowlable) {
                bowlers.add((Bowlable) p);
            }
        }
        return bowlers;
    }

    private static Ball readManualBall(Scanner scanner, int overNum, int ballNum, String strikerName) {
        while (true) {
            System.out.print("Ball " + (overNum - 1) + "." + ballNum + " (" + strikerName + ") [0/1/2/3/4/6, W=Wicket, WD=Wide, NB=NoBall]: ");
            String input = scanner.nextLine().trim().toUpperCase();

            switch (input) {
                case "0":
                    return new Ball(0, ExtraType.NONE, WicketType.NONE);
                case "1":
                    return new Ball(1, ExtraType.NONE, WicketType.NONE);
                case "2":
                    return new Ball(2, ExtraType.NONE, WicketType.NONE);
                case "3":
                    return new Ball(3, ExtraType.NONE, WicketType.NONE);
                case "4":
                    return new Ball(4, ExtraType.NONE, WicketType.NONE);
                case "6":
                    return new Ball(6, ExtraType.NONE, WicketType.NONE);
                case "WD":
                    return new Ball(1, ExtraType.WIDE, WicketType.NONE);
                case "NB":
                    return new Ball(1, ExtraType.NO_BALL, WicketType.NONE);
                case "W":
                    WicketType wt = readWicketType(scanner);
                    return new Ball(0, ExtraType.NONE, wt);
                default:
                    System.out.println("Invalid delivery code. Enter 0, 1, 2, 3, 4, 6, W, WD, or NB.");
            }
        }
    }

    private static WicketType readWicketType(Scanner scanner) {
        System.out.print("Wicket type (1=BOWLED, 2=CAUGHT, 3=LBW, 4=RUN_OUT, 5=STUMPED) [default 1]: ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "2":
                return WicketType.CAUGHT;
            case "3":
                return WicketType.LBW;
            case "4":
                return WicketType.RUN_OUT;
            case "5":
                return WicketType.STUMPED;
            default:
                return WicketType.BOWLED;
        }
    }

    private static Ball generateRandomBall(Random random) {
        int roll = random.nextInt(100);
        if (roll < 25) {
            return new Ball(0, ExtraType.NONE, WicketType.NONE);
        } else if (roll < 55) {
            return new Ball(1, ExtraType.NONE, WicketType.NONE);
        } else if (roll < 70) {
            return new Ball(2, ExtraType.NONE, WicketType.NONE);
        } else if (roll < 82) {
            return new Ball(4, ExtraType.NONE, WicketType.NONE);
        } else if (roll < 89) {
            return new Ball(6, ExtraType.NONE, WicketType.NONE);
        } else if (roll < 93) {
            return new Ball(1, ExtraType.WIDE, WicketType.NONE);
        } else if (roll < 95) {
            return new Ball(1, ExtraType.NO_BALL, WicketType.NONE);
        } else {
            WicketType[] types = {WicketType.BOWLED, WicketType.CAUGHT, WicketType.LBW};
            return new Ball(0, ExtraType.NONE, types[random.nextInt(types.length)]);
        }
    }

    private static void printBallCommentary(Ball ball, String strikerName, String bowlerName, Player striker, int runsBefore) {
        if (ball.isWicket()) {
            System.out.println(CommentaryGenerator.generateWicketCommentary(strikerName, bowlerName, WicketType.BOWLED));
        } else if (ball.getExtraType() != null && ball.getExtraType() != ExtraType.NONE) {
            System.out.println(CommentaryGenerator.generateExtraCommentary(bowlerName, ball.getExtraType(), ball.getRuns()));
        } else {
            System.out.println(CommentaryGenerator.generateRunCommentary(strikerName, bowlerName, ball.getRuns()));
            if (striker != null) {
                int runsAfter = striker.getRunsScored();
                if ((runsBefore < 50 && runsAfter >= 50) || (runsBefore < 100 && runsAfter >= 100)) {
                    String milestone = CommentaryGenerator.generateMilestoneCommentary(strikerName, runsAfter);
                    if (!milestone.isEmpty()) {
                        System.out.println(milestone);
                    }
                }
            }
        }
    }

    private static void saveToDatabase(Match match, Team team1, Team team2, MatchDAO matchDAO) {
        try {
            matchDAO.saveMatch(match);
            PlayerDAO playerDAO = new PlayerDAO();
            List<Player> t1Players = team1.getPlayers();
            for (int i = 0; i < t1Players.size(); i++) {
                playerDAO.savePlayer(t1Players.get(i), team1.getTeamName());
            }
            List<Player> t2Players = team2.getPlayers();
            for (int i = 0; i < t2Players.size(); i++) {
                playerDAO.savePlayer(t2Players.get(i), team2.getTeamName());
            }
            System.out.println("Match and player records saved to MySQL.");
        } catch (DatabaseException e) {
            System.out.println("Database save error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Could not save to MySQL: " + e.getMessage());
        }
    }

    private static void showRegisteredPlayers(PlayerRegistry registry) {
        List<Player> all = registry.getAllPlayers();
        if (all.isEmpty()) {
            System.out.println("No players registered in this session yet. Start a match first.");
            return;
        }
        System.out.println("\nRegistered Players (" + registry.getTotalRegisteredCount() + "):");
        for (int i = 0; i < all.size(); i++) {
            Player p = all.get(i);
            System.out.println((i + 1) + ". " + p.getName() + " | " + p.getRole() + " | Runs: " + p.getRunsScored() + " | Wickets: " + p.getWicketsTaken());
        }
    }

    private static void readSavedReport() {
        if (!MatchFileReader.fileExists(REPORT_FILE)) {
            System.out.println("No saved report found yet. Finish a match first.");
            return;
        }
        try {
            System.out.println("\n" + MatchFileReader.readReport(REPORT_FILE));
        } catch (IOException e) {
            System.out.println("Failed to read report: " + e.getMessage());
        }
    }

    private static void showDatabaseHistory(MatchDAO matchDAO) {
        try {
            List<String> matches = matchDAO.getAllMatches();
            if (matches.isEmpty()) {
                System.out.println("No match records found in MySQL.");
                return;
            }
            System.out.println("\nSaved Matches in MySQL:");
            for (int i = 0; i < matches.size(); i++) {
                System.out.println(matches.get(i));
            }
        } catch (DatabaseException e) {
            System.out.println("Could not load match history: " + e.getMessage());
        }
    }

    private static void testDatabase() {
        try {
            DBConnection.testConnection();
        } catch (Exception e) {
            System.out.println("Connection test failed: " + e.getMessage());
        }
    }
}