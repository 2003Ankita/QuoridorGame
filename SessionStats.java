import java.util.List;

/**
 * Tracks session-level stats across rounds:
 * total games played, ties, and per-player results.
 */
class SessionStats {
    private int totalGames = 0;
    private int ties = 0;

    /**
     * Records that a round/game has completed.
     * Increments totalGames.
     */
    public void recordGame() { totalGames++; }

    /**
     * Records that the last round ended in a tie.
     * Increments ties.
     */
    public void recordTie() { ties++; }

    /**
     * @return total number of rounds played so far.
     */
    public int getTotalGames() {
        return totalGames;
    }

    /**
     * Builds a human-readable summary of the session:
     * total rounds, ties, and each player's wins and boxes.
     *
     * @param roster list of players in this session
     * @return formatted scoreboard string
     */
    public String summary(List<Player> roster) {
        StringBuilder sb = new StringBuilder();
        sb.append("\nSummary of the Game : \n");
        sb.append("Total rounds played: ").append(totalGames).append('\n');
        sb.append("Ties: ").append(ties).append('\n');
        for (Player p : roster) {
            sb.append("Player/Team ").append(p.name())
                    .append(" — Wins: ").append(p.wins())
                    .append(", Boxes claimed: ").append(p.boxes())
                    .append('\n');
        }
        return sb.toString();
    }
}