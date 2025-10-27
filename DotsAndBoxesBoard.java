import java.util.Arrays;

/**
 * Board state + logic for Dots and Boxes.
 * Tracks drawn edges, box ownership, per-player scores, and renders the grid.
 */
class DotsAndBoxesBoard extends Board {
    private final int boxRows, boxCols;
    private final boolean[][] horizontalEdges; // true if that horizontal edge is claimed
    private final boolean[][] verticalEdges;   // true if that vertical edge is claimed
    private final int[][] boxOwners;           // -1 if unclaimed, else player index
    private final int playerCount;
    private final int[] boxesClaimedByPlayer;  // per-player box counts
    private int totalClaimedBoxes = 0;

    /**
     * Creates a Dots and Boxes board of size boxRows x boxCols for N players.
     * Initializes all edges as unclaimed and all boxes as unowned.
     * Also clears the inherited Tile grid.
     *
     * @param boxesRows number of boxes vertically
     * @param boxesCols number of boxes horizontally
     * @param players   number of players (min 2)
     */
    public DotsAndBoxesBoard(int boxesRows, int boxesCols, int players) {
        super(boxesRows, boxesCols);
        if (boxesRows < 1 || boxesCols < 1) throw new IllegalArgumentException("m,n >= 1");

        this.boxRows = boxesRows;
        this.boxCols = boxesCols;
        this.playerCount = Math.max(2, players);

        this.horizontalEdges = new boolean[boxRows + 1][boxCols];
        this.verticalEdges   = new boolean[boxRows][boxCols + 1];

        this.boxOwners = new int[boxRows][boxCols];
        for (int r = 0; r < boxRows; r++) Arrays.fill(this.boxOwners[r], -1);

        this.boxesClaimedByPlayer = new int[this.playerCount];

        // clear Pieces in inherited Tile grid
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c].setPiece(null);
            }
        }
    }

    /**
     * @return number of box rows on this board.
     */
    public int rows() { return boxRows; }

    /**
     * @return number of box columns on this board.
     */
    public int cols() { return boxCols; }

    /**
     * Checks if an edge coordinate is valid for the board.
     *
     * @param isHorizontal true for horizontal edge, false for vertical
     * @param edgeRowIndex row index of the edge
     * @param edgeColIndex col index of the edge
     * @return true if the edge indices are within bounds
     */
    public boolean isEdgeInBounds(boolean isHorizontal, int edgeRowIndex, int edgeColIndex) {
        if (isHorizontal)
            return edgeRowIndex >= 0 && edgeRowIndex <= boxRows
                    && edgeColIndex >= 0 && edgeColIndex < boxCols;
        return edgeRowIndex >= 0 && edgeRowIndex < boxRows
                && edgeColIndex >= 0 && edgeColIndex <= boxCols;
    }

    /**
     * Checks if an edge has already been claimed.
     *
     * @param isHorizontal true for horizontal edge, false for vertical
     * @param edgeRowIndex row index of the edge
     * @param edgeColIndex col index of the edge
     * @return true if that edge is already drawn
     */
    public boolean isClaimed(boolean isHorizontal, int edgeRowIndex, int edgeColIndex) {
        return isHorizontal
                ? horizontalEdges[edgeRowIndex][edgeColIndex]
                : verticalEdges[edgeRowIndex][edgeColIndex];
    }

    /**
     * Returns the owner index of a box, or -1 if unclaimed.
     *
     * @param row box row
     * @param col box col
     * @return player index, or -1 if nobody owns it
     */
    public int boxOwner(int row, int col) { return boxOwners[row][col]; }

    /**
     * @return a copy of how many boxes each player has claimed.
     */
    public int[] playerBoxCounts() {
        return Arrays.copyOf(boxesClaimedByPlayer, boxesClaimedByPlayer.length);
    }

    /**
     * @return true if every box on the board has been claimed.
     */
    public boolean allBoxesClaimed() {
        return totalClaimedBoxes == boxRows * boxCols;
    }

    /**
     * Claims an edge for a player and checks if this closes any boxes.
     * Also assigns any completed boxes to that player.
     *
     * @param isHorizontal true if claiming a horizontal edge, else vertical
     * @param edgeRowIndex row index of the edge
     * @param edgeColIndex col index of the edge
     * @param playerIndex  index of the player claiming
     * @return how many boxes were completed by placing this edge
     *
     * @throws IllegalArgumentException if edge is out of bounds
     * @throws IllegalStateException    if the edge was already taken
     */
    public int claimEdge(boolean isHorizontal, int edgeRowIndex, int edgeColIndex, int playerIndex) {
        if (!isEdgeInBounds(isHorizontal, edgeRowIndex, edgeColIndex))
            throw new IllegalArgumentException("Edge out of bounds");
        if (isClaimed(isHorizontal, edgeRowIndex, edgeColIndex))
            throw new IllegalStateException("Edge already claimed");

        if (isHorizontal) horizontalEdges[edgeRowIndex][edgeColIndex] = true;
        else              verticalEdges[edgeRowIndex][edgeColIndex]   = true;

        int closed = 0;
        if (isHorizontal) {
            // box above
            if (edgeRowIndex > 0 && isBoxComplete(edgeRowIndex - 1, edgeColIndex)) {
                claimBox(edgeRowIndex - 1, edgeColIndex, playerIndex);
                closed++;
            }
            // box below
            if (edgeRowIndex < boxRows && isBoxComplete(edgeRowIndex, edgeColIndex)) {
                claimBox(edgeRowIndex, edgeColIndex, playerIndex);
                closed++;
            }
        } else {
            // box to the left
            if (edgeColIndex > 0 && isBoxComplete(edgeRowIndex, edgeColIndex - 1)) {
                claimBox(edgeRowIndex, edgeColIndex - 1, playerIndex);
                closed++;
            }
            // box to the right
            if (edgeColIndex < boxCols && isBoxComplete(edgeRowIndex, edgeColIndex)) {
                claimBox(edgeRowIndex, edgeColIndex, playerIndex);
                closed++;
            }
        }
        return closed;
    }

    /**
     * Checks if all four edges around a given box are claimed.
     *
     * @param row box row
     * @param col box col
     * @return true if that box is closed
     */
    private boolean isBoxComplete(int row, int col) {
        return horizontalEdges[row][col]
                && horizontalEdges[row + 1][col]
                && verticalEdges[row][col]
                && verticalEdges[row][col + 1];
    }

    /**
     * Marks a box as owned by a player, updates that player's score,
     * updates total claimed boxes, and records ownership in the Tile grid.
     *
     * @param row         box row
     * @param col         box col
     * @param playerIndex index of player who completed it
     */
    private void claimBox(int row, int col, int playerIndex) {
        if (boxOwners[row][col] == -1) {
            boxOwners[row][col] = playerIndex;
            boxesClaimedByPlayer[playerIndex]++;
            totalClaimedBoxes++;

            // also reflect ownership in the Board's Tile grid via a Piece
            grid[row][col].setPiece(new Piece(playerIndex + 1));
        }
    }

    /**
     * Renders the current board state as ASCII:
     * - dots and edges,
     * - vertical bars,
     * - box owner letter (A, B, C, ...) inside claimed boxes.
     */
    @Override
    public void render() {
        for (int row = 0; row <= boxRows; row++) {
            // draw top line of dots + horizontal edges
            StringBuilder top = new StringBuilder();
            for (int col = 0; col <= boxCols; col++) {
                top.append(".");
                if (col < boxCols) {
                    top.append(horizontalEdges[row][col] ? "——" : "  ");
                }
            }
            System.out.println(top);

            // draw vertical edges + box ownership row
            if (row < boxRows) {
                StringBuilder middle = new StringBuilder();
                for (int col = 0; col <= boxCols; col++) {
                    middle.append(verticalEdges[row][col] ? "|" : " ");
                    if (col < boxCols) {
                        Piece p = grid[row][col].getPiece();
                        char cellChar;
                        if (p == null) {
                            cellChar = ' ';
                        } else {
                            int owner = p.getValue() - 1;
                            cellChar = (char) ('A' + owner); // A for player 0, B for player 1, etc.
                        }
                        middle.append(' ').append(cellChar);
                    }
                }
                System.out.println(middle);
            }
        }
    }
}