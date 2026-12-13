public class PlayerValidator {
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        String trimmed = name.trim();
        for (int i = 0; i < trimmed.length(); i++) {
            char ch = trimmed.charAt(i);
            if (!Character.isLetter(ch) && ch != ' ' && ch != '.') {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidAge(int age) {
        return age >= 12 && age <= 55;
    }

    public static boolean isValidJerseyNumber(int jerseyNumber) {
        return jerseyNumber >= 0 && jerseyNumber <= 999;
    }

    public static boolean isValidRole(String role) {
        if (role == null) {
            return false;
        }
        String r = role.trim().toUpperCase();
        return r.equals("BATSMAN") || r.equals("BOWLER") || r.equals("ALL-ROUNDER") || r.equals("ALLROUNDER") || r.equals("WICKETKEEPER") || r.equals("WICKET-KEEPER");
    }

    public static void validatePlayer(String name, int age, int jerseyNumber, String role) throws InvalidInputException {
        if (!isValidName(name)) {
            throw new InvalidInputException("Player Name", String.valueOf(name));
        }
        if (!isValidAge(age)) {
            throw new InvalidInputException("Age", String.valueOf(age));
        }
        if (!isValidJerseyNumber(jerseyNumber)) {
            throw new InvalidInputException("Jersey Number", String.valueOf(jerseyNumber));
        }
        if (!isValidRole(role)) {
            throw new InvalidInputException("Role", String.valueOf(role));
        }
    }
}