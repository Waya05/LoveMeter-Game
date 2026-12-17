package service;

/**
 * ResultMessageService
 * Maps a FLAMES result to a fixed percentage and descriptive message.
 * Uses conditional statements only — no randomization.
 */
public class ResultMessageService {

    /**
     * Returns the compatibility percentage for a given FLAMES result.
     * Conditional statements — no Math.random() or any randomization.
     */
    public int getPercentage(String flamesResult) {
        if      (flamesResult.equals("Marriage"))   return 95;
        else if (flamesResult.equals("Love"))       return 85;
        else if (flamesResult.equals("Affection"))  return 70;
        else if (flamesResult.equals("Friends"))    return 55;
        else if (flamesResult.equals("Siblings"))   return 40;
        else /* Enemy */                            return 10;
    }

    /**
     * Returns the display message for a given FLAMES result.
     * Conditional statements only.
     */
    public String getMessage(String flamesResult) {
        if      (flamesResult.equals("Marriage"))   return "PERFECT MATCH! \uD83D\uDC8D";
        else if (flamesResult.equals("Love"))       return "TRUE LOVE! \u2764\uFE0F";
        else if (flamesResult.equals("Affection"))  return "GOOD MATCH! \uD83C\uDF38";
        else if (flamesResult.equals("Friends"))    return "GREAT FRIENDS! \uD83D\uDE0A";
        else if (flamesResult.equals("Siblings"))   return "JUST LIKE SIBLINGS! \uD83D\uDC6B";
        else /* Enemy */                            return "BETTER BE FRIENDS! \uD83D\uDE05";
    }

    /**
     * Returns the FLAMES full word for display.
     */
    public String getFlamesWord(String flamesResult) {
        return flamesResult.toUpperCase();
    }
}
