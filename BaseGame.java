import java.util.ArrayList;
import java.util.List;

/**
 * BaseGame is an abstract superclass for all game types (e.g. Quoridor, Slide Puzzle, etc.).
 * It manages shared game logic such as:
 * - who the players are,
 * - whose turn it currently is,
 * - and how to advance to the next player's turn.
 *
 * It also holds a PuzzleView, which is responsible for interacting with the user
 * (for example: printing the board, asking for moves, etc.).
 *
 * Concrete game classes extend this and implement game-specific behavior like
 * how the game starts and what the game is called.
 */
abstract class BaseGame {

    /**
     * The view used to present game state and interact with the user.
     * This might handle rendering the board, showing prompts, etc.
     */
    protected final PuzzleView view;

    /**
     * The list of players participating in this game.
     * Players are stored in turn order.
     */
    protected final List<Player> players = new ArrayList<>();

    /**
     * Index (into the players list) of the player whose turn it currently is.
     * Starts at 0 by default.
     */
    protected int currentPlayerIndex = 0;

    /**
     * Creates a new game controller with the given view.
     *
     * @param view the PuzzleView implementation to use for I/O and rendering.
     */
    protected BaseGame(PuzzleView view) {
        this.view = view;
    }

    /**
     * Returns the display name of the game.
     * This is typically used in menus or summaries.
     *
     * @return a human-readable game name (e.g. "Quoridor", "Slide Puzzle").
     */
    public abstract String name();

    /**
     * Starts the game.
     * This should set up the initial state of the game, run the main game loop,
     * and handle turn-by-turn play until the game ends.
     *
     * @return true if the game completed normally (e.g. someone won),
     *         false if the game was aborted early (e.g. user quit).
     */
    public abstract boolean start();

    /**
     * Returns the player whose turn it currently is.
     *
     * @return the active Player.
     */
    protected Player currentPlayer() {
        return players.get(currentPlayerIndex);
    }

    /**
     * Advances the turn to the next player in the list.
     * Once the last player has taken a turn, it wraps around to the first player.
     *
     * Example:
     * - If there are 3 players and currentPlayerIndex is 1,
     *   calling nextPlayer() will set currentPlayerIndex to 2.
     * - If currentPlayerIndex was 2 (last player), it wraps back to 0.
     */
    protected void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

}
