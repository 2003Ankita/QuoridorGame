/**
 * Represents a generic 2D game board made up of Tiles.
 * This class is meant to be extended by specific games
 * (e.g. Quoridor board, Slide Puzzle board, etc.).
 *
 * A Board tracks:
 * - its dimensions (rows x cols),
 * - a 2D grid of Tile objects at fixed coordinates,
 * - and provides common helpers like accessing size or state.
 *
 * Subclasses are responsible for how the board is displayed (rendered)
 * and possibly how it's used in gameplay.
 */
abstract class Board {

    /** Number of rows in the board. This is fixed after construction. */
    protected final int rows;

    /** Number of columns in the board. This is fixed after construction. */
    protected final int cols;

    /**
     * The 2D grid of tiles. Each position [r][c] in this array corresponds
     * to the Tile at row r and column c on the board.
     *
     * Note: This array is created and fully initialized in the constructor.
     */
    protected final Tile[][] grid;

    /**
     * Creates a new Board with the given number of rows and columns.
     * For every (row, col) position, this constructor creates a Tile
     * and stores it in the grid.
     *
     * @param rows the number of rows on the board. Must be > 0 for a valid board.
     * @param cols the number of columns on the board. Must be > 0 for a valid board.
     */
    protected Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new Tile[rows][cols];

        // Initialize each position in the grid with a Tile at (r, c).
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = new Tile(r, c);
            }
        }
    }

    /**
     * Returns the number of rows in this board.
     *
     * @return total row count.
     */
    public int rows() {
        return rows;
    }

    /**
     * Returns the number of columns in this board.
     *
     * @return total column count.
     */
    public int cols() {
        return cols;
    }

    /**
     * Returns the full 2D Tile grid representing the current board state.
     * This gives direct access to each Tile, which includes which Piece (if any)
     * is currently sitting there.
     *
     * @return a reference to the underlying Tile[][] board.
     *         Note: callers can mutate the tiles through this reference.
     */
    public Tile[][] state() {
        return grid;
    }

    /**
     * Renders (prints/displays) the board in a way that makes sense
     * for the specific game.
     *
     * This is abstract because different games want different formatting.
     * For example:
     * - Quoridor may want to show walls between tiles.
     * - Slide puzzle may want simple numbers in a grid.
     *
     * Implementations typically print to the console in a text-based UI.
     */
    public abstract void render();
}