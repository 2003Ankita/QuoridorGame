import java.util.List;

/**
 * Runs one round of Dots & Boxes:
 * - sets up the board,
 * - loops through turns,
 * - validates/claims edges,
 * - awards boxes and extra turns,
 * - declares winner,
 * - then asks to replay / change game / quit.
 */
class DotsAndBoxesGame extends BaseGame {
    private final SessionStats session;
    private DotsAndBoxesBoard board;

    /**
     * Creates a Dots & Boxes game with a view, players, and shared session stats.
     *
     * @param view    user I/O handler
     * @param roster  players in turn order
     * @param session session-wide stats tracker
     */
    public DotsAndBoxesGame(PuzzleView view, List<Player> roster, SessionStats session) {
        super(view);
        this.players.addAll(roster);
        this.session = session;
    }

    /**
     * @return the game name ("Dots & Boxes").
     */
    @Override public String name() { return "Dots & Boxes"; }

    /**
     * Small immutable edge selection: orientation + grid position.
     */
    private static final class Edge {
        final boolean isHorizontal;
        final int rowIndex;
        final int colIndex;

        /**
         * Creates an edge reference at (rowIndex, colIndex),
         * either horizontal or vertical.
         */
        Edge(boolean isHorizontal, int rowIndex, int colIndex) {
            this.isHorizontal = isHorizontal;
            this.rowIndex = rowIndex;
            this.colIndex = colIndex;
        }
    }

    /**
     * Main game loop:
     * - asks for board size,
     * - builds a new board,
     * - cycles through turns until all boxes are claimed or user quits,
     * - updates session stats,
     * - prompts P/C/Q to continue, change game, or exit.
     *
     * @return true to go back to main menu, false to exit program
     */
    @Override
    public boolean start() {
        for (Player p : players) p.resetSessionStats();

        view.println("\nLet's play Dots & Boxes ");
        int boxRows = view.readInt("Enter number of rows (rows >= 1): ", 1, 50);
        int boxCols = view.readInt("Enter number of cols (col >= 1): ", 1, 50);
        this.board = new DotsAndBoxesBoard(boxRows, boxCols, players.size());
        this.currentPlayerIndex = 0;

        // turn loop
        while (!board.allBoxesClaimed()) {
            render();
            Player p = currentPlayer();
            view.println(p.name() + ", it's your turn. Choose a dot and edge.");

            Edge edge = readEdgeSelection(boxRows, boxCols);
            if (edge == null) { // user ended round early
                view.println("Quitting round early.");
                break;
            }

            if (!board.isEdgeInBounds(edge.isHorizontal, edge.rowIndex, edge.colIndex)) {
                view.println("Edge out of bounds for this board. Try again.");
                continue;
            }
            if (board.isClaimed(edge.isHorizontal, edge.rowIndex, edge.colIndex)) {
                view.println("");
                view.println("That line is already drawn. Please choose a different edge.");
                continue;
            }

            int boxesClosed = board.claimEdge(
                    edge.isHorizontal, edge.rowIndex, edge.colIndex, currentPlayerIndex
            );
            players.get(currentPlayerIndex).addBoxes(boxesClosed);

            if (boxesClosed == 0) {
                nextPlayer();
            } else {
                view.println("Nice! You closed " + boxesClosed + " box(es) and go again.");
            }
        }

        render();
        announceResultsAndUpdateStats();

        // post-round options
        while (true) {
            String ans = view.readWord("DO you wanna Play again = P, change game = C, or quit = Q?: ");
            if (ans.equalsIgnoreCase("P")) {
                return start();
            } else if (ans.equalsIgnoreCase("C")) {
                return true;
            } else if (ans.equalsIgnoreCase("Q")) {
                System.out.println(session.summary(players));
                System.out.println("Thanks for playing!");
                return false;
            }
            view.println("Please enter P / C / Q.");
        }
    }

    /**
     * Reads a user-selected edge:
     * - user picks a dot (row,col),
     * - picks orientation H/V,
     * - then picks direction (L/R or T/B),
     * - returns that edge, or null if user quits.
     *
     * @param boxRows board row count (for validation prompts)
     * @param boxCols board col count
     * @return Edge chosen by the user, or null to end round
     */
    private Edge readEdgeSelection(int boxRows, int boxCols) {
        while (true) {
            int dotRow = view.readInt("Enter dot row [0.." + boxRows + "] (or -1 to quit): ", -1, boxRows);
            if (dotRow == -1) return null;
            int dotCol = view.readInt("Enter dot column [0.." + boxCols + "]: ", 0, boxCols);

            String orientationInput = view.readWord(
                    "Select orientation for drawing the line: H (horizontal) or V (vertical) or enter Q to end the round: "
            ).trim().toUpperCase();
            if (orientationInput.equals("Q")) return null;

            if (orientationInput.equals("H")) {
                String directionInput = view.readWord(
                        "Choose horizontal direction from this dot: (L = Left, R = Right) : "
                ).trim().toUpperCase();

                if (isRight(directionInput)) {
                    // going right means horizontal edge at (dotRow, dotCol)
                    if (dotCol > boxCols - 1) {
                        view.println("No dot to the RIGHT from (" + dotRow + "," + dotCol + ").Please enter valid value.");
                        continue;
                    }
                    return new Edge(true, dotRow, dotCol);

                } else if (isLeft(directionInput)) {
                    // going left means horizontal edge just before this dot
                    if (dotCol < 1) {
                        view.println("No dot to the LEFT from (" + dotRow + "," + dotCol + ").Please enter valid value.");
                        continue;
                    }
                    return new Edge(true, dotRow, dotCol - 1);

                } else {
                    view.println("Please enter following values only L or R.");
                }

            } else if (orientationInput.equals("V")) {
                String directionInput = view.readWord(
                        "Choose the vertical direction from this dot :  (T = Top, B = Bottom): "
                ).trim().toUpperCase();

                if (isBottom(directionInput)) {
                    // going down means vertical edge at (dotRow, dotCol)
                    if (dotRow > boxRows - 1) {
                        view.println("No dot to the BOTTOM from (" + dotRow + "," + dotCol + ").");
                        continue;
                    }
                    return new Edge(false, dotRow, dotCol);

                } else if (isTop(directionInput)) {
                    // going up means vertical edge above this dot
                    if (dotRow < 1) {
                        view.println("No dot to the TOP from (" + dotRow + "," + dotCol + ").");
                        continue;
                    }
                    return new Edge(false, dotRow - 1, dotCol);

                } else {
                    view.println("Please enter following values only T or B.");
                }

            } else {
                view.println("Please enter H or V (or Q).");
            }
        }
    }

    /**
     * @return true if user input indicates "left".
     */
    private boolean isLeft(String s)  { return s.equals("L") || s.equals("LEFT"); }

    /**
     * @return true if user input indicates "right".
     */
    private boolean isRight(String s) { return s.equals("R") || s.equals("RIGHT"); }

    /**
     * @return true if user input indicates "top".
     */
    private boolean isTop(String s)   { return s.equals("T") || s.equals("TOP"); }

    /**
     * @return true if user input indicates "bottom"
     *         (accepts minor typo "BOTTON").
     */
    private boolean isBottom(String s){
        return s.equals("B") || s.equals("BOTTOM") || s.equals("BOTTON");
    }

    /**
     * Determines winner / tie, updates wins and session stats,
     * and prints running scoreboard (boxes + wins per player).
     */
    private void announceResultsAndUpdateStats() {
        int[] boxCountsPerPlayer = board.playerBoxCounts();
        int bestCount = -1, winnerIndex = -1, tiedAtBest = 0;
        for (int i = 0; i < boxCountsPerPlayer.length; i++) {
            if (boxCountsPerPlayer[i] > bestCount) {
                bestCount = boxCountsPerPlayer[i];
                winnerIndex = i;
                tiedAtBest = 1;
            } else if (boxCountsPerPlayer[i] == bestCount) {
                tiedAtBest++;
            }
        }

        if (board.allBoxesClaimed()) {
            if (tiedAtBest == 1) {
                Player p = players.get(winnerIndex);
                p.addWin();
                view.println("Congratulations, " + p.name() + "! You win with " + bestCount + " boxes.");
            } else {
                view.println("It's a tie with " + bestCount + " boxes.");
                session.recordTie();
            }
        } else {
            view.println("Round ended before completion. Current box counts shown above.");
        }

        session.recordGame();

        StringBuilder sb = new StringBuilder("Running score — ");
        int[] counts = board.playerBoxCounts();
        for (int i = 0; i < players.size(); i++) {
            sb.append(markFor(i))
                    .append(": boxes=")
                    .append(counts[i])
                    .append(", wins=")
                    .append(players.get(i).wins())
                    .append("  ");
        }
        System.out.println(sb);
    }

    /**
     * Renders the board to console:
     * - dots and drawn edges,
     * - claimed boxes labeled A, B, C...,
     * - plus current per-player box counts.
     */
    private void render() {
        int boxRows = board.rows();
        int boxCols = board.cols();

        for (int row = 0; row <= boxRows; row++) {
            // draw top border row (dots + horizontal edges)
            StringBuilder top = new StringBuilder();
            for (int col = 0; col <= boxCols; col++) {
                top.append(".");
                if (col < boxCols) top.append(board.isClaimed(true, row, col) ? "——" : "  ");
            }
            System.out.println(top);

            // draw middle row (vertical edges + box ownership)
            if (row < boxRows) {
                StringBuilder middle = new StringBuilder();
                for (int col = 0; col <= boxCols; col++) {
                    middle.append(board.isClaimed(false, row, col) ? "|" : " ");
                    if (col < boxCols) {
                        Piece piece = board.grid[row][col].getPiece();
                        char cellChar;
                        if (piece == null) {
                            cellChar = ' ';
                        } else {
                            int ownerIndex = piece.getValue() - 1;
                            cellChar = markFor(ownerIndex);
                        }
                        middle.append(' ').append(cellChar);
                    }
                }
                System.out.println(middle);
            }
        }

        // per-player box counts for this round
        StringBuilder sb = new StringBuilder("Scores of this game: ");
        int[] counts = board.playerBoxCounts();
        for (int i = 0; i < players.size(); i++) {
            sb.append(markFor(i))
                    .append("=")
                    .append(counts[i])
                    .append("  ");
        }
        System.out.println(sb);
    }

    /**
     * Maps player index 0→'A', 1→'B', ... 25→'Z', then wraps.
     *
     * @param idx player index
     * @return letter used to mark that player's boxes
     */
    private static char markFor(int idx) {
        return (char) ('A' + (idx % 26));
    }
}
