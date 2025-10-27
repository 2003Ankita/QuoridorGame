/**
 * Represents a single square (cell) on the board.
 * A Tile knows its fixed position (row, col) and may hold a Piece.
 */
class Tile {

    /** The row index of this tile on the board/grid. */
    private final int row;

    /** The column index of this tile on the board/grid. */
    private final int col;

    /** The piece currently on this tile, or null if the tile is empty. */
    private Piece piece;

    /**
     * Creates a Tile at the given board position with no piece on it.
     *
     * @param row the row index of this tile.
     * @param col the column index of this tile.
     */
    Tile(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * Returns the Piece currently on this tile.
     *
     * @return the Piece on this tile, or null if the tile is empty.
     */
    public Piece getPiece() {
        return piece;
    }

    /**
     * Places a Piece on this tile (overwriting any existing piece).
     *
     * @param p the Piece to place on this tile. May be null if you want to clear the tile.
     */
    public void setPiece(Piece p) {
        this.piece = p;
    }

    /**
     * Checks whether this tile is currently empty.
     *
     * @return true if there is no Piece on this tile, false otherwise.
     */
    public boolean isEmpty() {
        return piece == null;
    }
}