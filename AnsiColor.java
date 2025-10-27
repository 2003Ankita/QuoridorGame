/**
 * Utility for ANSI text colors in the console.
 * Provides standard color codes, lookup by name, and validation.
 */
class AnsiColor {
    public static final String RESET   = "\u001B[0m";
    public static final String RED     = "\u001B[31m";
    public static final String GREEN   = "\u001B[32m";
    public static final String YELLOW  = "\u001B[33m";
    public static final String BLUE    = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN    = "\u001B[36m";
    public static final String WHITE   = "\u001B[37m";

    /**
     * Returns the ANSI escape code for a given color name.
     * Falls back to RESET if the name is unknown.
     *
     * @param colorName e.g. "red", "blue"
     * @return ANSI code string for that color
     */
    public static String codeFor(String colorName) {
        switch (colorName.toLowerCase()) {
            case "red":     return RED;
            case "green":   return GREEN;
            case "yellow":  return YELLOW;
            case "blue":    return BLUE;
            case "magenta": return MAGENTA;
            case "cyan":    return CYAN;
            case "white":   return WHITE;
            default:        return RESET;
        }
    }

    /**
     * Checks if the given color name is one of the supported colors.
     *
     * @param colorName user-provided color string
     * @return true if it's a recognized color, false otherwise
     */
    public static boolean isValidColor(String colorName) {
        switch (colorName.toLowerCase()) {
            case "red":
            case "green":
            case "yellow":
            case "blue":
            case "magenta":
            case "cyan":
            case "white":
                return true;
            default:
                return false;
        }
    }
}