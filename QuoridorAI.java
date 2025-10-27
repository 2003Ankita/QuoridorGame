/**
 * Very simple Quoridor AI.
 * Chooses a move direction that moves the pawn toward its goal.
 * (Currently does not place walls.)
 */
class QuoridorAI {

    /**
     * Decides the AI's action.
     * Tries to move the pawn in a preferred direction (toward the goal),
     * checking move legality with movePawnPreview().
     * Returns a command array like:
     *   ["MOVE", direction]
     * or (in future) ["WALL", orient, r, c].
     *
     * @param board   current QuoridorBoard
     * @param aiIndex which player index the AI controls
     * @return chosen action
     */
    public String[] chooseAction(QuoridorBoard board, int aiIndex) {

        // we'll only MOVE for now

        // where is this pawn currently?
        int row = board.getPawnRow(aiIndex);
        int col = board.getPawnCol(aiIndex);

        // preferred directions by player:
        // - player 0: go DOWN (toward bottom)
        // - player 1: go UP (toward top)
        // fallback order tries sideways, then opposite
        java.util.List<String> candidates = new java.util.ArrayList<>();

        if (aiIndex == 0) {
            candidates.add("DOWN");
            candidates.add("LEFT");
            candidates.add("RIGHT");
            candidates.add("UP");
        } else if (aiIndex == 1) {
            candidates.add("UP");
            candidates.add("LEFT");
            candidates.add("RIGHT");
            candidates.add("DOWN");
        } else {
            // basic default for players 2/3
            candidates.add("UP");
            candidates.add("LEFT");
            candidates.add("RIGHT");
            candidates.add("DOWN");
        }

        // pick the first legal candidate
        for (String dir : candidates) {
            if (board.movePawnPreview(aiIndex, dir)) {
                return new String[] { "MOVE", dir };
            }
        }

        // if stuck, still return something predictable
        return new String[] { "MOVE", "UP" };
    }
}