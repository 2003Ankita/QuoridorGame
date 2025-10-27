class Player {
    private final String name;
    private int sessionWins = 0;
    private int sessionBoxes = 0;

    /**
     * Creates a new player/team with the given name.
     * Initializes wins and boxes to 0.
     */
    Player(String name) { this.name = name; }

    /**
     * @return this player's name (does not change).
     */
    public String name() { return name; }

    /**
     * Adds the given number of boxes to this round's total.
     *
     * @param boxes number of boxes to add for the current round
     */
    public void addBoxes(int boxes) { sessionBoxes += boxes; }

    /**
     * Increments this player's total session wins by 1.
     */
    public void addWin() { sessionWins++; }

    /**
     * @return how many boxes this player has in the current round.
     */
    public int boxes() { return sessionBoxes; }

    /**
     * @return how many rounds this player has won in this session.
     */
    public int wins() { return sessionWins; }

    /**
     * Resets this player's per-round box count to 0
     * (call at the start of a new round).
     */
    public void resetSessionStats() { sessionBoxes = 0; }
}
