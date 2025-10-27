import java.util.ArrayList;
import java.util.List;

/**
 * Main driver / menu controller.
 * Lets the user pick a game, manages the shared session stats,
 * and handles quitting.
 */
class GameHub {
    private final PuzzleView view = new PuzzleView();
    private final SessionStats session = new SessionStats();
    private List<Player> roster = new ArrayList<>();

    /**
     * Top-level loop:
     * - shows game menu,
     * - builds the right game object,
     * - runs it,
     * - either returns to menu or exits.
     *
     * Exits only if user chooses Quit in menu
     * or the game returns false from start().
     */
    public void run() {
        view.println("Welcome! This program lets you play either Sliding Puzzle or Dots & Boxes : ");
        while (true) {
            view.println("\nChoose a game to play :\n  1) Sliding Puzzle\n  2) Dots & Boxes\n  3) Quoridor\n  4) Quit");
            int choice = view.readInt("Enter which game to play 1/2/3 or to Quit Select option 4 : ", 1, 4);

            if (choice == 4) {
                quitAndReport();
                return;
            }

            BaseGame game;

            if (choice == 1) {
                // Sliding Puzzle needs exactly two players/teams
                ensureTwoPlayerOrTwoTeamRoster();
                game = new SlidingPuzzleGame(view, roster, session);

            } else if (choice == 2) {
                // Dots & Boxes also needs exactly two players/teams
                ensureTwoPlayerOrTwoTeamRoster();
                game = new DotsAndBoxesGame(view, roster, session);

            } else {
                // Quoridor: it will gather its own player config
                roster = new ArrayList<>();
                roster.add(new Player("P1"));
                roster.add(new Player("P2"));
                roster.add(new Player("P3"));
                roster.add(new Player("P4"));
                game = new QuoridorGame(view, roster, session);
            }

            // game.start() returns:
            // - true  → go back to main menu (change game)
            // - false → exit entire program
            boolean backToMenu = game.start();
            if (!backToMenu) return;
        }
    }

    /**
     * Builds a roster of exactly two Player objects:
     * either two individual players or two teams,
     * based on user choice.
     */
    private void ensureTwoPlayerOrTwoTeamRoster() {
        roster = new ArrayList<>();
        int mode = view.readInt("Select play mode (enter 1 for two players or 2 for two teams) : ", 1, 2);
        if (mode == 1) {
            roster.add(new Player(view.readWord("Enter Player 1 name: ")));
            roster.add(new Player(view.readWord("Enter Player 2 name: ")));
        } else {
            roster.add(new Player(view.readWord("Enter Team A name: ")));
            roster.add(new Player(view.readWord("Enter Team B name: ")));
        }
    }

    /**
     * Prints a final session summary (rounds, wins, boxes, ties),
     * then says goodbye.
     */
    private void quitAndReport() {
        view.println(session.summary(roster));
        view.println("Goodbye! See you next time");
    }
}