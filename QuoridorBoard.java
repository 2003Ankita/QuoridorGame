import java.util.LinkedList;
import java.util.Queue;

/**
 * Quoridor board state and rules.
 * Tracks pawn positions, walls, players, movement, wall placement legality,
 * rendering, and win detection.
 */
class QuoridorBoard extends Board {

    private final int maxPlayers;
    private final int size;

    private final int[] pawnRow;
    private final int[] pawnCol;

    // Human-readable color name ("Red", "Blue", ...)
    private final String[] pawnColorLabel;
    // ANSI color code used for rendering
    private final String[] pawnAnsiColor;

    private final int[] wallsLeft;

    // -1 = no wall; otherwise index of player who placed it
    private final int[][] horizontalWallsOwner;
    private final int[][] verticalWallsOwner;

    private final String[] playerNames;
    private String[] playerInitials;

    /**
     * Builds a Quoridor board of given size.
     * Initializes pawns in starting positions, assigns colors and wall counts,
     * and sets up empty wall grids.
     *
     * @param boardSize       board dimension (e.g. 9 for 9x9)
     * @param playerCount     number of players (2–4)
     * @param playerColors    color labels for each player
     * @param wallsPerPlayer  how many walls each player starts with
     */
    public QuoridorBoard(int boardSize,
                         int playerCount,
                         String[] playerColors,
                         int wallsPerPlayer) {

        super(boardSize, boardSize);
        this.size = boardSize;
        this.maxPlayers = playerCount;

        this.pawnRow = new int[playerCount];
        this.pawnCol = new int[playerCount];

        this.pawnColorLabel = new String[playerCount];
        this.pawnAnsiColor  = new String[playerCount];

        this.wallsLeft = new int[playerCount];

        this.horizontalWallsOwner = new int[size - 1][size];
        this.verticalWallsOwner   = new int[size][size - 1];

        this.playerNames = new String[playerCount];
        this.playerInitials = new String[playerCount];

        // init empty walls
        for (int row = 0; row < size - 1; row++)
            for (int col = 0; col < size; col++)
                horizontalWallsOwner[row][col] = -1;
        for (int row = 0; row < size; row++)
            for (int col = 0; col < size - 1; col++)
                verticalWallsOwner[row][col] = -1;

        // set player colors + initial wall counts
        for (int player = 0; player < playerCount; player++) {
            pawnColorLabel[player] = playerColors[player];
            pawnAnsiColor[player]  = AnsiColor.codeFor(playerColors[player]);
            wallsLeft[player]      = wallsPerPlayer;
        }

        // place pawns in standard starting spots and mark board grid
        int mid = size / 2;
        if (playerCount >= 1) {
            pawnRow[0] = 0;
            pawnCol[0] = mid;
            grid[pawnRow[0]][pawnCol[0]].setPiece(new Piece(1));
        }
        if (playerCount >= 2) {
            pawnRow[1] = size - 1;
            pawnCol[1] = mid;
            grid[pawnRow[1]][pawnCol[1]].setPiece(new Piece(2));
        }
        if (playerCount >= 3) {
            pawnRow[2] = mid;
            pawnCol[2] = 0;
            grid[pawnRow[2]][pawnCol[2]].setPiece(new Piece(3));
        }
        if (playerCount >= 4) {
            pawnRow[3] = mid;
            pawnCol[3] = size - 1;
            grid[pawnRow[3]][pawnCol[3]].setPiece(new Piece(4));
        }
    }

    /**
     * Sets the display name for a player (used in render/status lines).
     *
     * @param index player index
     * @param name  name to show
     */
    public void setPlayerName(int index, String name) {
        if (index >= 0 && index < playerNames.length) {
            playerNames[index] = name;
        }
    }

    /**
     * Sets the character/initial used to draw that player's pawn on the board.
     *
     * @param index player index
     * @param init  short label (e.g. "A", "B")
     */
    public void setPlayerInitial(int index, String init) {
        if (playerInitials == null) {
            playerInitials = new String[maxPlayers];
        }
        if (index >= 0 && index < maxPlayers) {
            playerInitials[index] = init;
        }
    }

    /**
     * @return board dimension (size x size).
     */
    public int boardSize() { return size; }

    /**
     * @return how many players are in this game.
     */
    public int playerCount() { return maxPlayers; }

    /**
     * @return the row of the given player's pawn.
     */
    public int getPawnRow(int playerIndex) { return pawnRow[playerIndex]; }

    /**
     * @return the column of the given player's pawn.
     */
    public int getPawnCol(int playerIndex) { return pawnCol[playerIndex]; }

    /**
     * @return the color label for a given player (e.g. "Red").
     */
    public String getPawnColor(int playerIndex) {
        return pawnColorLabel[playerIndex];
    }

    /**
     * @return how many walls this player can still place.
     */
    public int getWallsLeft(int playerIndex) { return wallsLeft[playerIndex]; }

    /**
     * Checks if the player has reached their goal side,
     * i.e. whether they've won.
     *
     * Player 0: must reach bottom row.
     * Player 1: must reach top row.
     * Player 2: must reach rightmost col.
     * Player 3: must reach leftmost col.
     *
     * @param playerIndex player to test
     * @return true if that player is at their goal
     */
    public boolean isWinner(int playerIndex) {
        if (playerIndex == 0) {
            return pawnRow[0] == size - 1;
        }
        if (playerIndex == 1 && maxPlayers >= 2) {
            return pawnRow[1] == 0;
        }
        if (playerIndex == 2 && maxPlayers >= 3) {
            return pawnCol[2] == size - 1;
        }
        if (playerIndex == 3 && maxPlayers >= 4) {
            return pawnCol[3] == 0;
        }
        return false;
    }

    /**
     * Attempts to move a pawn for playerIndex in the given direction
     * ("Up","Down","Left","Right").
     * Respects board bounds, checks for blocking walls,
     * and supports jumping over another pawn.
     *
     * @param playerIndex which pawn to move
     * @param dir         direction string
     * @return true if the move succeeded
     */
    public boolean movePawn(int playerIndex, String dir) {
        dir = dir.toUpperCase();
        int row = pawnRow[playerIndex];
        int col = pawnCol[playerIndex];

        int newR = row;
        int newC = col;

        if (dir.equalsIgnoreCase("Up")) {
            if (row <= 0) return false;
            if (horizontalWallsOwner[row - 1][col] != -1) return false;
            newR = row - 1;
        } else if ( dir.equalsIgnoreCase("Down")) {
            if (row >= size - 1) return false;
            if (horizontalWallsOwner[row][col] != -1) return false;
            newR = row + 1;
        } else if (dir.equalsIgnoreCase("Left")) {
            if (col <= 0) return false;
            if (verticalWallsOwner[row][col - 1] != -1) return false;
            newC = col - 1;
        } else if (dir.equalsIgnoreCase("Right")) {
            if (col >= size - 1) return false;
            if (verticalWallsOwner[row][col] != -1) return false;
            newC = col + 1;
        } else {
            return false;
        }

        // handle pawn collision -> attempt jump over
        for (int other = 0; other < maxPlayers; other++) {
            if (other == playerIndex) continue;
            if (pawnRow[other] == newR && pawnCol[other] == newC) {
                int jumpR = newR;
                int jumpC = newC;

                if (dir.equalsIgnoreCase("Up"))    jumpR = newR - 1;
                else if (dir.equalsIgnoreCase("Down"))  jumpR = newR + 1;
                else if (dir.equalsIgnoreCase("Left"))  jumpC = newC - 1;
                else if (dir.equalsIgnoreCase("Right")) jumpC = newC + 1;

                // must still be inside board
                if (jumpR >= 0 && jumpR < size && jumpC >= 0 && jumpC < size) {
                    System.out.println("Collision happened, thus moving ahead.");
                    newR = jumpR;
                    newC = jumpC;
                } else {
                    return false;
                }
                break;
            }
        }

        // commit move on board
        grid[row][col].setPiece(null);
        pawnRow[playerIndex] = newR;
        pawnCol[playerIndex] = newC;
        grid[newR][newC].setPiece(new Piece(playerIndex + 1));

        return true;
    }

    /**
     * Attempts to place a wall at (row,col) with orientation "H" or "V".
     * Validates:
     * - player still has walls,
     * - target position is in bounds and empty,
     * - wall doesn't completely block any player's path to goal.
     * If valid, decrements that player's remaining walls.
     *
     * @param playerIndex   player placing the wall
     * @param orientation   "H" for horizontal, "V" for vertical
     * @param row           wall row index
     * @param col           wall column index
     * @return true if placed successfully
     */
    public boolean placeWall(int playerIndex, String orientation, int row, int col) {
        orientation = orientation.toUpperCase();
        if (wallsLeft[playerIndex] <= 0) {
            System.out.println("No walls left to place.");
            return false;
        }

        // 1) bounds + occupancy
        if (orientation.equalsIgnoreCase("H")) {
            if (row < 0 || row >= size - 1 || col < 0 || col >= size)
                return false;
            if (horizontalWallsOwner[row][col] != -1) {
                System.out.println("Wall already exists here.");
                return false;
            }
        } else if (orientation.equalsIgnoreCase("V")) {
            if (row < 0 || row >= size || col < 0 || col >= size - 1)
                return false;
            if (verticalWallsOwner[row][col] != -1) {
                System.out.println("Wall already exists here.");
                return false;
            }
        } else {
            return false;
        }

        // 2) temporarily place wall
        if (orientation.equalsIgnoreCase("H")) {
            horizontalWallsOwner[row][col] = playerIndex;
        } else {
            verticalWallsOwner[row][col] = playerIndex;
        }

        // 3) path legality check (no player may be trapped)
        boolean blocksSelf = !pathExists(playerIndex);
        boolean blocksOpponent = false;
        for (int player = 0; player < maxPlayers; player++) {
            if (player == playerIndex) continue;
            if (!pathExists(player)) {
                blocksOpponent = true;
                break;
            }
        }

        // 4) undo if illegal
        if (blocksSelf) {
            if (orientation.equalsIgnoreCase("H")) horizontalWallsOwner[row][col] = -1;
            else verticalWallsOwner[row][col] = -1;
            System.out.println("You cannot block yourself. Wall placement canceled.");
            return false;
        }

        if (blocksOpponent) {
            if (orientation.equalsIgnoreCase("H")) horizontalWallsOwner[row][col] = -1;
            else verticalWallsOwner[row][col] = -1;
            System.out.println("You cannot block your opponent. Wall placement canceled.");
            return false;
        }

        // 5) commit
        wallsLeft[playerIndex]--;
        System.out.println("Wall placed successfully.");
        return true;
    }

    /**
     * Preview-only: checks if a pawn move is legal in a direction
     * ("U","D","L","R") without actually moving it.
     *
     * @param playerIndex which pawn
     * @param dir         direction char(s)
     * @return true if that move is allowed
     */
    public boolean movePawnPreview(int playerIndex, String dir) {
        dir = dir.toUpperCase();
        int row = pawnRow[playerIndex];
        int col = pawnCol[playerIndex];
        int newR = row;
        int newC = col;

        if (dir.equalsIgnoreCase("U")) {
            if (row <= 0) return false;
            if (horizontalWallsOwner[row-1][col] != -1) return false;
            newR = row - 1;
        } else if (dir.equalsIgnoreCase("D")) {
            if (row >= size - 1) return false;
            if (horizontalWallsOwner[row][col] != -1) return false;
            newR = row + 1;
        } else if (dir.equalsIgnoreCase("L")) {
            if (col <= 0) return false;
            if (verticalWallsOwner[row][col-1] != -1) return false;
            newC = col - 1;
        } else if (dir.equalsIgnoreCase("R")) {
            if (col >= size - 1) return false;
            if (verticalWallsOwner[row][col] != -1) return false;
            newC = col + 1;
        } else {
            return false;
        }

        // cannot preview-move into an occupied pawn square
        for (int other = 0; other < maxPlayers; other++) {
            if (other == playerIndex) continue;
            if (pawnRow[other] == newR && pawnCol[other] == newC) {
                return false;
            }
        }
        return true;
    }

    /**
     * Preview-only: checks if a wall placement ("H"/"V", row,col)
     * is in bounds and currently empty.
     * Does not check path blocking.
     *
     * @param playerIndex player placing wall
     * @param orientation "H" or "V"
     * @param row           row
     * @param c           col
     * @return true if that slot is free and the player has walls left
     */
    public boolean canPlaceWallPreview(int playerIndex, String orientation, int row, int c) {
        orientation = orientation.toUpperCase();
        if (wallsLeft[playerIndex] <= 0) return false;

        if (orientation.equalsIgnoreCase("H")) {
            if (row < 0 || row >= size - 1 || c < 0 || c >= size) return false;
            return (horizontalWallsOwner[row][c] == -1);
        } else if (orientation.equalsIgnoreCase("V")) {
            if (row < 0 || row >= size || c < 0 || c >= size - 1) return false;
            return (verticalWallsOwner[row][c] == -1);
        }
        return false;
    }

    /**
     * Returns an ASCII/ANSI chunk used to render a wall segment
     * for a given player index.
     * Horizontal walls show "===" in that player's color,
     * vertical walls show "|" in that player's color,
     * or blanks if no wall.
     */
    private String wallGlyphFor(int pIndex, boolean horizontal) {
        if (pIndex < 0) {
            return horizontal ? "   " : " ";
        }
        String colorCode = pawnAnsiColor[pIndex];
        String reset     = AnsiColor.RESET;
        if (horizontal) {
            return colorCode + "===" + reset;
        } else {
            return colorCode + "|" + reset;
        }
    }

    /**
     * Renders the current Quoridor board:
     * - grid cells with pawns (in color),
     * - vertical and horizontal colored walls,
     * - and a status/scoreboard line for each player.
     */
    @Override
    public void render() {

        // top border
        StringBuilder firstTopLine = new StringBuilder();
        for (int column = 0; column < size; column++) {
            firstTopLine.append("+");
            firstTopLine.append("   ");
        }
        firstTopLine.append("+");
        System.out.println(firstTopLine);

        // for each board row:
        for (int row = 0; row < size; row++) {

            // render row of cells + vertical walls
            StringBuilder midLine = new StringBuilder();
            for (int column = 0; column < size; column++) {

                // left boundary / internal vertical wall
                if (column == 0) {
                    if (verticalWallsOwner[row][0] != -1) {
                        int owner = verticalWallsOwner[row][0];
                        String colorCode = pawnAnsiColor[owner];
                        String reset     = AnsiColor.RESET;
                        midLine.append(colorCode).append("|").append(reset);
                    } else {
                        midLine.append("|");
                    }
                } else {
                    if (verticalWallsOwner[row][column-1] != -1) {
                        int owner = verticalWallsOwner[row][column-1];
                        String colorCode = pawnAnsiColor[owner];
                        String reset     = AnsiColor.RESET;
                        midLine.append(colorCode).append("|").append(reset);
                    } else {
                        midLine.append(" ");
                    }
                }

                // cell content: pawn initial in color, or "."
                Piece piece = grid[row][column].getPiece();
                if (piece == null) {
                    midLine.append(" . ");
                } else {
                    int owner = piece.getValue() - 1;
                    String colorCode = pawnAnsiColor[owner];
                    String reset     = AnsiColor.RESET;

                    String init = playerInitials[owner];
                    if (init == null || init.isEmpty()) {
                        init = playerNames[owner] != null && !playerNames[owner].isEmpty()
                                ? playerNames[owner].substring(0,1).toUpperCase()
                                : "?";
                    }

                    midLine.append(" ")
                            .append(colorCode).append(init).append(reset)
                            .append(" ");
                }

                // right outer border at end of row
                if (column == size - 1) {
                    midLine.append("|");
                }
            }
            System.out.println(midLine);

            // render horizontal walls beneath this row
            StringBuilder bottomLine = new StringBuilder();
            for (int col = 0; col < size; col++) {
                bottomLine.append("+");
                if (row < size - 1 && horizontalWallsOwner[row][col] != -1) {
                    int owner = horizontalWallsOwner[row][col];
                    String colorCode = pawnAnsiColor[owner];
                    String reset     = AnsiColor.RESET;
                    bottomLine.append(colorCode).append("===").append(reset);
                } else {
                    bottomLine.append("   ");
                }
            }
            bottomLine.append("+");
            System.out.println(bottomLine);
        }

        // status line for each player (pos + walls left)
        System.out.println("Scoreboard / Status:");
        for (int i = 0; i < maxPlayers; i++) {
            String colorCode = pawnAnsiColor[i];
            String reset     = AnsiColor.RESET;

            String label;
            if (playerNames != null && playerNames[i] != null && !playerNames[i].isEmpty()) {
                label = playerNames[i];
            } else {
                label = pawnColorLabel[i];
            }

            System.out.println(
                    colorCode + label + reset +
                            " at (" + pawnRow[i] + "," + pawnCol[i] + "), walls left=" + wallsLeft[i]
            );
        }
    }

    /**
     * BFS reachability check:
     * returns true if the given playerIndex still has
     * at least one legal path to their goal row/col,
     * respecting current walls.
     *
     * Used to reject illegal wall placements.
     */
    private boolean pathExists(int playerIndex) {
        boolean[][] visited = new boolean[size][size];
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{pawnRow[playerIndex], pawnCol[playerIndex]});
        visited[pawnRow[playerIndex]][pawnCol[playerIndex]] = true;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int down = cur[0], left = cur[1];

            // goal check per player
            if ((playerIndex == 0 && down == size - 1) ||   // reach bottom
                    (playerIndex == 1 && down == 0) ||          // reach top
                    (playerIndex == 2 && left == size - 1) ||   // reach right
                    (playerIndex == 3 && left == 0)) {          // reach left
                return true;
            }

            // Up
            if (down > 0 && horizontalWallsOwner[down - 1][left] == -1 && !visited[down - 1][left]) {
                visited[down - 1][left] = true;
                queue.add(new int[]{down - 1, left});
            }
            // Down
            if (down < size - 1 && horizontalWallsOwner[down][left] == -1 && !visited[down + 1][left]) {
                visited[down + 1][left] = true;
                queue.add(new int[]{down + 1, left});
            }
            // Left
            if (left > 0 && verticalWallsOwner[down][left - 1] == -1 && !visited[down][left - 1]) {
                visited[down][left - 1] = true;
                queue.add(new int[]{down, left - 1});
            }
            // Right
            if (left < size - 1 && verticalWallsOwner[down][left] == -1 && !visited[down][left + 1]) {
                visited[down][left + 1] = true;
                queue.add(new int[]{down, left + 1});
            }
        }

        return false;
    }
}
