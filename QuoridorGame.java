import java.util.List;

/**
 * Quoridor game controller.
 * Handles:
 * - setup (board size, players, colors, AI/human mix),
 * - turn loop (move pawn / place wall),
 * - win detection,
 * - replay / change game / quit flow,
 * - summary printing.
 */
class QuoridorGame extends BaseGame {
    private int realPlayerCount;        // number of active players in this round (2 or 4, or 2 with AI)
    private final SessionStats session; // shared session stats across games
    private QuoridorBoard board;        // board state and rules
    private QuoridorAI aiHelper = new QuoridorAI();

    private boolean[] aiControlled;     // marks which player slots are AI

    /**
     * Creates a QuoridorGame with a view, an initial placeholder roster,
     * and the shared session stats.
     *
     * @param view     I/O handler
     * @param roster   list of Player objects (will be filled/overwritten)
     * @param session  session stats tracker
     */
    public QuoridorGame(PuzzleView view, List<Player> roster, SessionStats session) {
        super(view);
        this.players.addAll(roster);
        this.session = session;
    }

    /**
     * Prints available pawn colors with ANSI previews.
     * Used during setup.
     */
    private void printColorMenu() {
        System.out.println("Choose a color:");
        System.out.println("  " + AnsiColor.codeFor("red")     + "red"     + AnsiColor.RESET);
        System.out.println("  " + AnsiColor.codeFor("green")   + "green"   + AnsiColor.RESET);
        System.out.println("  " + AnsiColor.codeFor("yellow")  + "yellow"  + AnsiColor.RESET);
        System.out.println("  " + AnsiColor.codeFor("blue")    + "blue"    + AnsiColor.RESET);
        System.out.println("  " + AnsiColor.codeFor("magenta") + "magenta" + AnsiColor.RESET);
        System.out.println("  " + AnsiColor.codeFor("cyan")    + "cyan"    + AnsiColor.RESET);
        System.out.println("  " + AnsiColor.codeFor("white")   + "white"   + AnsiColor.RESET);
    }

    /**
     * @return the game name ("Quoridor").
     */
    @Override
    public String name() { return "Quoridor"; }

    /**
     * Runs one full round of Quoridor:
     * - asks board size,
     * - asks if AI is involved,
     * - collects player names, colors, initials,
     * - creates QuoridorBoard,
     * - loops through turns (MOVE / WALL),
     * - stops on win or early quit,
     * - then offers P/C/Q (play again / change game / quit).
     *
     * @return true to go back to game menu, false to exit program
     */
    @Override
    public boolean start() {
        int playerCount;

        // reset per-round box/win counters
        for (Player p : players) p.resetSessionStats();

        view.println("\nLet's play Quoridor");

        // board size input (5,7,9)
        view.println("Select board size: 5 for (mini board), 7 for (mid board), or 9 for (standard board).");
        int boardSize = view.readInt("Enter board size: ", 5, 9);
        if (boardSize != 5 && boardSize != 7 && boardSize != 9) {
            boardSize = 9;
        }

        // AI yes/no
        view.println("Do you want to play against AI? (Y for Yes/N for No): ");
        String aiAns = view.readWord("> ").trim().toUpperCase();
        boolean vsAI = aiAns.equalsIgnoreCase("Y");

        // decide playerCount (2 with AI, or 2/4 humans)
        if (vsAI) {
            playerCount = 2;
            this.realPlayerCount = 2;
            view.println("AI opponent selected. Total players will be: 2 (You vs AI)");
        } else {
            playerCount = view.readInt("How many players will play the game? Enter 2 or 4: ", 2, 4);
            if (playerCount != 2 && playerCount != 4) {
                playerCount = 2;
            }
            this.realPlayerCount = playerCount;
        }

        // collect player info (names, initials, colors, AI flags)
        String[] playerColors   = new String[playerCount];
        String[] playerInitials = new String[playerCount];
        aiControlled            = new boolean[playerCount];

        if (playerCount == 2 && vsAI) {
            // human vs AI setup
            String p0Name = view.readWord("Enter your name: ");
            players.set(0, new Player(p0Name));
            players.set(1, new Player("AI"));

            aiControlled[0] = false;
            aiControlled[1] = true;

            // color for human (must be valid)
            String color0 = null;
            while (true) {
                printColorMenu();
                String attempt = view.readWord(
                        "Select color for " + p0Name + ": "
                ).trim().toLowerCase();

                if (!AnsiColor.isValidColor(attempt)) {
                    System.out.println("Select color from menu.");
                    continue;
                }
                color0 = attempt;
                break;
            }
            playerColors[0]   = color0;
            playerInitials[0] = p0Name.substring(0,1).toUpperCase();

            // AI gets an automatic different color
            if (!color0.equalsIgnoreCase("cyan")) {
                playerColors[1] = "cyan";
            } else {
                playerColors[1] = "magenta";
            }
            playerInitials[1] = "A"; // AI initial

        } else {
            // all-human setup (2 or 4 players)
            for (int i = 0; i < playerCount; i++) {
                String pname = view.readWord("Enter Player " + (i+1) + " name: ");
                players.set(i, new Player(pname));
                aiControlled[i] = false;
                playerInitials[i] = pname.substring(0,1).toUpperCase();

                // unique color selection
                String chosenColor;
                while (true) {
                    printColorMenu();
                    String attempt = view.readWord(
                            "Select color for " + pname + ": "
                    ).trim().toLowerCase();

                    if (!AnsiColor.isValidColor(attempt)) {
                        System.out.println("Select color from menu.");
                        continue;
                    }

                    boolean duplicate = false;
                    for (int k = 0; k < i; k++) {
                        if (playerColors[k].equalsIgnoreCase(attempt)) {
                            duplicate = true;
                            break;
                        }
                    }
                    if (duplicate) {
                        System.out.println("Color already taken. Please choose a different color.");
                        continue;
                    }

                    chosenColor = attempt;
                    break;
                }

                playerColors[i] = chosenColor;
            }
        }

        // walls per player, scaled by board size
        int wallsPerPlayer;
        if (boardSize == 5) wallsPerPlayer = 5;
        else if (boardSize == 7) wallsPerPlayer = 8;
        else wallsPerPlayer = 10;

        // build the board
        board = new QuoridorBoard(boardSize, playerCount, playerColors, wallsPerPlayer);
        for (int player = 0; player < playerCount; player++) {
            board.setPlayerName(player, players.get(player).name());
            board.setPlayerInitial(player, playerInitials[player]);
        }

        this.currentPlayerIndex = 0;

        // gameplay loop: each turn either MOVE or WALL
        while (true) {
            render();

            Player current = players.get(currentPlayerIndex);

            // ----- AI TURN -----
            if (aiControlled[currentPlayerIndex]) {

                String[] action = aiHelper.chooseAction(board, currentPlayerIndex);

                if (action[0].equals("MOVE")) {
                    boolean moved = board.movePawn(currentPlayerIndex, action[1]);
                    if (!moved) {
                        System.out.println("AI tried to move " + action[1] + " but failed");
                    } else {
                        System.out.println("AI made move " + action[1] + ".");
                    }
                } else if (action[0].equals("WALL")) {
                    String orient = action[1];
                    int row = Integer.parseInt(action[2]);
                    int col = Integer.parseInt(action[3]);
                    board.placeWall(currentPlayerIndex, orient, row, col);
                }

                if (board.isWinner(currentPlayerIndex)) {
                    render();
                    view.println("Congratulations, " + current.name() + "! You reached the goal!");
                    current.addWin();
                    session.recordGame();
                    break;
                }

                nextPlayer();
                continue;
            }

            // ----- HUMAN TURN -----
            view.println(current.name() + ", it's your turn.");
            view.println("Enter action: MOVE or WALL (or Q to quit round): ");
            view.print("> ");
            String action = view.readWord("").trim().toUpperCase();

            if (action.equalsIgnoreCase("Q")) {
                view.println("Quitting round early.");
                break;
            }

            boolean turnConsumed = false;

            if (action.equalsIgnoreCase("MOVE")) {
                String dir = view.readWord("Choose Direction (Up/Down/Left/Right): ")
                        .trim().toUpperCase();

                boolean moved = board.movePawn(currentPlayerIndex, dir);
                if (!moved) {
                    view.println("Illegal move. Please Try again.");
                    continue;
                }
                turnConsumed = true;

            } else if (action.equalsIgnoreCase("WALL")) {
                String orient = view.readWord("Orientation H or V: ")
                        .trim().toUpperCase();
                int r = view.readInt("Row to place wall: ", 0, board.boardSize() - 1);
                int c = view.readInt("Col to place wall: ", 0, board.boardSize() - 1);

                boolean placed = board.placeWall(currentPlayerIndex, orient, r, c);
                if (!placed) {
                    view.println("Illegal wall placement. Try again.");
                    continue;
                }
                turnConsumed = true;

            } else {
                view.println("Please enter MOVE, WALL, or Q.");
                continue;
            }

            // win check after the move/wall
            if (board.isWinner(currentPlayerIndex)) {
                render();
                view.println("Congratulations, " + current.name() + "! You reached the goal!");
                current.addWin();
                session.recordGame();
                break;
            }

            if (turnConsumed) {
                nextPlayer();
            }
        }

        // ----- POST-ROUND MENU -----
        while (true) {
            String ans = view.readWord("Do you wanna Play again = P, change game = C, or quit = Q?: ");
            if (ans.equalsIgnoreCase("P")) {
                return start();
            } else if (ans.equalsIgnoreCase("C")) {
                return true;
            } else if (ans.equalsIgnoreCase("Q")) {

                // Quoridor summary:
                // show total rounds + per-player wins for players who actually played
                System.out.println("\nSummary of the Game : ");
                System.out.println("Total rounds played: " + session.getTotalGames());

                for (int player = 0; player < realPlayerCount; player++) {
                    Player p = players.get(player);
                    System.out.println("Player " + p.name() + " - Wins: " + p.wins());
                }

                System.out.println("Thanks for playing!");
                return false;
            }

            view.println("Please enter the following values : P / C / Q.");
        }
    }

    /**
     * Renders the current board state by delegating to QuoridorBoard.
     */
    private void render() {
        board.render();
    }

    /**
     * Advances turn to next active player.
     * Wraps within realPlayerCount (not the full original players list).
     */
    @Override
    protected void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % realPlayerCount;
    }
}