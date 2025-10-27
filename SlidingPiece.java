/**
 * Represents a tile placed at a specific (row, col) position
 * in the sliding puzzle grid.
 */
class SlidingPiece {
    private final SlidingTile tile;
    private final int row;
    private final int col;

    /**
     * Creates a placed piece: a tile and its position on the board.
     *
     * @param tile the tile at this position
     * @param row  row index of the tile
     * @param col  column index of the tile
     */
    SlidingPiece(SlidingTile tile, int row, int col) {
        this.tile = tile;
        this.row = row;
        this.col = col;
    }

    /**
     * @return the tile at this board position.
     */
    SlidingTile tile() {
        return tile;
    }

    /**
     * @return this piece's row index.
     */
    int row() {
        return row;
    }

    /**
     * @return this piece's column index.
     */
    int col() {
        return col;
    }

    /**
     * Checks if this piece is directly next to another piece
     * (up, down, left, or right).
     *
     * @param other the other piece to compare to
     * @return true if they are adjacent in Manhattan distance 1
     */
    boolean isAdjacentTo(SlidingPiece other) {
        return Math.abs(this.row - other.row) + Math.abs(this.col - other.col) == 1;
    }
}