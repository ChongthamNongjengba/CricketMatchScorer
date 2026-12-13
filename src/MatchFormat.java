public enum MatchFormat {
    T10("T10", 10, 2),
    T20("T20", 20, 4),
    ODI("ODI", 50, 10),
    TEST("TEST", 90, 90);

    private final String formatName;
    private final int maxOvers;
    private final int maxOversPerBowler;

    MatchFormat(String formatName, int maxOvers, int maxOversPerBowler) {
        this.formatName = formatName;
        this.maxOvers = maxOvers;
        this.maxOversPerBowler = maxOversPerBowler;
    }

    public String getFormatName() {
        return formatName;
    }

    public int getMaxOvers() {
        return maxOvers;
    }

    public int getMaxOversPerBowler() {
        return maxOversPerBowler;
    }

    public static MatchFormat fromString(String input) throws InvalidInputException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException("Match Format", "empty");
        }
        String normalized = input.trim().toUpperCase();
        for (MatchFormat format : MatchFormat.values()) {
            if (format.formatName.equalsIgnoreCase(normalized)) {
                return format;
            }
        }
        throw new InvalidInputException("Match Format", input);
    }
}