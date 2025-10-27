import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Sliding puzzle game controller.
 * Handles setup, turns, moves, win detection, replay/quit flow,
 * and tracks session stats across rounds.
 */
class SlidingPuzzleGame extends BaseGame {
    private final SessionStats session;
    private SlidingBoard board;

    /**
     * Builds a new SlidingPuzzleGame with a view, list of players, and session stats.
     *
     * @param view    I/O and display handler
     * @param roster  players in turn order
     * @param session shared session stats (wins, summary, etc.)
     */
    public SlidingPuzzleGame(PuzzleView view, List<Player> roster, SessionStats session) {
        super(view);
        this.players.addAll(roster);
        this.session = session;
    }

    /**
     * @return the display name of this game ("Sliding Puzzle").
     */
    @Override
    public String name() { return "Sliding Puzzle"; }

    /**
     * Runs one full round of the sliding puzzle:
     * - asks for board size,
     * - shuffles into a solvable state,
     * - loops through turns,
     * - handles moves and win check,
     * - then asks whether to replay / change game / quit.
     *
     * @return true if caller should go back to game selection,
     *         false if caller should exit the program
     */
    @Override
    public boolean start() {
        int rowCount = view.readInt("Puzzle rows (>=2): ", 2, 20);
        int colCount = view.readInt("Puzzle cols (>=2): ", 2, 20);
        this.board = new SlidingBoard(rowCount, colCount);
        this.currentPlayerIndex = 0;

        // main turn loop
        while (true) {
            render();
            Player p = currentPlayer();
            int maxTileValue = rowCount * colCount - 1;

            int chosenTile = view.readInt(
                    p.name() + ", tile to slide (-1 to quit round): ",
                    -1,
                    maxTileValue
            );

            if (chosenTile == -1) {
                view.println("Quitting round early.");
                break;
            }

            boolean moved = board.movePiece(chosenTile);
            if (!moved) {
                view.println("Invalid move. Choose a tile adjacent to the blank.");
                continue;
            }

            if (board.isSolved()) {
                render();
                view.println("Congratulations, " + p.name() + "!");
                p.addWin();
                session.recordGame();
                break;
            }

            nextPlayer();
        }

        // post-round menu
        while (true) {
            String ans = view.readWord("Do you wanna Play again = P, change game = C, or quit = Q?: ");
            if (ans.equalsIgnoreCase("P")) {
                return start();
            } else if (ans.equalsIgnoreCase("C")) {
                return true;
            } else if (ans.equalsIgnoreCase("Q")) {
                System.out.println(session.summary(players));
                System.out.println("Thanks for playing!");
                return false;
            }
            view.println("Please enter the following values : P / C / Q.");
        }
    }

    /**
     * Prints the current board grid to the console
     * using "_" for the blank tile.
     */
    private void render() {
        for (int row = 0; row < board.rows(); row++) {
            for (int col = 0; col < board.cols(); col++) {
                SlidingTile t = board.tileState()[row][col];
                System.out.printf("%4s", t.isEmpty() ? "_" : t.getValue());
            }
            System.out.println();
        }
    }

    /**
     * SlidingBoard represents the puzzle grid:
     * - maintains the tiles,
     * - shuffles into a solvable start state,
     * - supports moves and solved-check,
     * - knows how to render itself.
     */
    static class SlidingBoard extends Board {
        private final SlidingTile[][] gridTiles;

        /**
         * Creates an rows x cols sliding puzzle board.
         * Fills tiles in order, then shuffles into a solvable config.
         *
         * @param rows number of rows (>=2)
         * @param cols number of columns (>=2)
         */
        SlidingBoard(int rows, int cols) {
            super(rows, cols);
            if (rows < 2 || cols < 2) throw new IllegalArgumentException();
            this.gridTiles = new SlidingTile[rows][cols];
            initOrdered();
            shuffleSolvable();
        }

        /**
         * Initializes the board in solved order:
         * 1,2,3,... and 0 as the blank in the bottom-right.
         */
        private void initOrdered() {
            int value = 1;
            for (int row = 0; row < rows; row++)
                for (int col = 0; col < cols; col++)
                    gridTiles[row][col] = new SlidingTile(value++);
            gridTiles[rows - 1][cols - 1] = new SlidingTile(0);
        }

        /**
         * Randomly shuffles tiles until a solvable permutation
         * is found, then writes that layout to gridTiles.
         */
        private void shuffleSolvable() {
            List<Integer> flatValues = new ArrayList<>(rows * cols);
            for (int row = 0; row < rows; row++)
                for (int col = 0; col < cols; col++)
                    flatValues.add(gridTiles[row][col].getValue());

            Random rng = new Random();
            do {
                Collections.shuffle(flatValues, rng);
            } while (!isSolvable(flatValues));

            int idx = 0;
            for (int row = 0; row < rows; row++)
                for (int col = 0; col < cols; col++)
                    gridTiles[row][col] = new SlidingTile(flatValues.get(idx++));
        }

        /**
         * Checks if a flattened tile ordering is solvable,
         * using inversion parity rules for N-puzzles.
         *
         * @param flat list of all tile values row-major, including 0
         * @return true if solvable for this board size, else false
         */
        private boolean isSolvable(List<Integer> flat) {
            int blankIndex = flat.indexOf(0);

            // collect non-zero tiles
            int[] nonBlank = new int[flat.size() - 1];
            int nbIdx = 0;
            for (int tileVal : flat)
                if (tileVal != 0) nonBlank[nbIdx++] = tileVal;

            // count inversions
            int inversionCount = 0;
            for (int leftIndex = 0; leftIndex < nonBlank.length; leftIndex++)
                for (int rightIndex = leftIndex + 1; rightIndex < nonBlank.length; rightIndex++)
                    if (nonBlank[leftIndex] > nonBlank[rightIndex]) inversionCount++;

            // classic N-puzzle solvability rules
            if (cols % 2 == 1) {
                // odd width: inversions must be even
                return inversionCount % 2 == 0;
            } else {
                // even width: depends on blank row from bottom + inversions
                int blankRow = blankIndex / cols;
                int blankRowFromBottom = rows - blankRow;
                return (blankRowFromBottom % 2 == 0)
                        ? (inversionCount % 2 == 1)
                        : (inversionCount % 2 == 0);
            }
        }

        /**
         * Attempts to move the tile with the given value into the blank.
         * Only succeeds if that tile is adjacent to the blank.
         *
         * @param tileValue the number on the tile to slide
         * @return true if the move was valid and performed, false otherwise
         */
        boolean movePiece(int tileValue) {
            SlidingPiece empty = null, target = null;

            // locate blank (0) and requested tile
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    SlidingTile t = gridTiles[row][col];
                    if (t.getValue() == 0) empty = new SlidingPiece(t, row, col);
                    if (t.getValue() == tileValue) target = new SlidingPiece(t, row, col);
                }
            }

            if (target == null || empty == null) return false;

            // swap if adjacent
            if (empty.isAdjacentTo(target)) {
                gridTiles[empty.row()][empty.col()]   =
                        new SlidingTile(target.tile().getValue());
                gridTiles[target.row()][target.col()] =
                        new SlidingTile(0);
                return true;
            }
            return false;
        }

        /**
         * Checks whether the puzzle is in solved order:
         * 1..(n-1) in row-major, blank (0) at the end.
         *
         * @return true if solved, false otherwise
         */
        boolean isSolved() {
            int expected = 1;
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    if (row == rows - 1 && col == cols - 1)
                        return gridTiles[row][col].getValue() == 0;

                    if (gridTiles[row][col].getValue() != expected++)
                        return false;
                }
            }
            return true;
        }

        /**
         * @return the current board tiles as a 2D array.
         */
        public SlidingTile[][] tileState() {
            return gridTiles;
        }

        /**
         * Prints the board to stdout.
         * Uses "_" for the blank (0).
         */
        @Override
        public void render() {
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    SlidingTile t = gridTiles[row][col];
                    System.out.printf("%4s", t.isEmpty() ? "_" : t.getValue());
                }
                System.out.println();
            }
        }
    }
}