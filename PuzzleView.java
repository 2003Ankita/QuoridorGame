import java.util.Scanner;

/**
 * Console I/O helper for all games.
 * Handles prompting, reading, and basic validation.
 */
class PuzzleView {
    private final Scanner in = new Scanner(System.in);

    /**
     * Prints a line of text with newline.
     *
     * @param s message to print
     */
    public void println(String s) { System.out.println(s); }

    /**
     * Prints text without newline.
     *
     * @param s message to print
     */
    public void print(String s) { System.out.print(s); }

    /**
     * Prompts and reads a single word (token), trimmed.
     *
     * @param prompt text to show before reading
     * @return next token from input
     */
    public String readWord(String prompt) {
        print(prompt);
        return in.next().trim();
    }

    /**
     * Consumes and discards the rest of the current line.
     * Used after numeric reads so leftover tokens don't interfere
     * with future line-based reads.
     */
    private void consumeLineRemainder() {
        if (in.hasNextLine()) {
            in.nextLine();
        }
    }

    /**
     * Prompts for an int in [lo, hi], keeps retrying until valid.
     * Prints an error message if input is not an int or out of range.
     *
     * @param prompt text to display
     * @param lo     inclusive lower bound
     * @param hi     inclusive upper bound
     * @return a validated integer between lo and hi
     */
    public int readInt(String prompt, int lo, int hi) {
        while (true) {
            print(prompt);
            if (in.hasNextInt()) {
                int v = in.nextInt();
                consumeLineRemainder();
                if (v >= lo && v <= hi) return v;
            } else {
                in.next(); // consume invalid token
            }
            println("Invalid input. Expect integer in [" + lo + ", " + hi + "].");
        }
    }

    /**
     * Prompts and reads an entire line (may include spaces).
     * Handles the common Scanner issue where a leftover newline
     * would otherwise return "".
     *
     * @param prompt text to display
     * @return trimmed full line from user
     */
    public String readLine(String prompt) {
        print(prompt);
        String rest = in.nextLine();
        if (rest.isEmpty()) return in.nextLine();
        return rest.trim();
    }
}