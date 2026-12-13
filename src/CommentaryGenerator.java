public class CommentaryGenerator {
    public static String generateRunCommentary(String batsmanName, String bowlerName, int runs) {
        if (runs == 0) {
            return bowlerName + " to " + batsmanName + " — dot ball, cleanly defended.";
        } else if (runs == 1) {
            return batsmanName + " nudges " + bowlerName + " into the gap for a quick single.";
        } else if (runs == 2) {
            return "Good running! " + batsmanName + " picks up two runs off " + bowlerName + ".";
        } else if (runs == 3) {
            return "Chased down near the boundary — " + batsmanName + " comes back for three.";
        } else if (runs == 4) {
            return "FOUR! Cracking shot by " + batsmanName + " off " + bowlerName + ", races to the fence!";
        } else if (runs == 6) {
            return "SIX! Huge hit from " + batsmanName + " off " + bowlerName + ", straight into the stands!";
        } else {
            return batsmanName + " scores " + runs + " runs off " + bowlerName + ".";
        }
    }

    public static String generateExtraCommentary(String bowlerName, ExtraType extraType, int runs) {
        String type = extraType != null ? String.valueOf(extraType) : "EXTRA";
        return "Extra delivery by " + bowlerName + " (" + type + ") — " + runs + " run(s) added.";
    }

    public static String generateWicketCommentary(String batsmanName, String bowlerName, WicketType wicketType) {
        String type = wicketType != null ? String.valueOf(wicketType) : "OUT";
        return "WICKET! " + batsmanName + " is out (" + type + ") off " + bowlerName + "!";
    }

    public static String generateMilestoneCommentary(String batsmanName, int runsScored) {
        if (runsScored >= 100 && runsScored < 106) {
            return "CENTURY! " + batsmanName + " raises the bat for a brilliant 100!";
        }
        if (runsScored >= 50 && runsScored < 56) {
            return "HALF-CENTURY! " + batsmanName + " brings up a well-made 50!";
        }
        return "";
    }
}