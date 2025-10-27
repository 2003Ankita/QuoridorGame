---------------------------------------------------------------------------
- Name: Ankita Patra
- BU ID:U38177365
- Email: @bu.edu
-Name: Priya Bajaria
-BU ID:U08184333
-Email:priya02@bu.edu


## Files
------------------------------------------------------------------------------------------------------------------------------
•   Main.java
•   This single file contains all classes needed for the Quoridor game:
•   Player – Stores name, session wins, and per-round box counts (used for other games too).
•   PuzzleView – Console I/O helper (prompts, reads, validates).
•   BaseGame (abstract) – Shared turn/roster logic for all games.
•   QuoridorBoard – Core Quoridor rules: pawn placement/moves, wall placement, legality checks (BFS path existence), rendering.
•   QuoridorGame – Game loop: setup (board size, players, AI), per-turn actions (MOVE/WALL), win detection, replay menu.
•   QuoridorAI – Simple “move-toward-goal” bot (used only if you choose AI).
•   SessionStats – Tracks total games and ties across the session.
•   GameHub – Top-level menu to choose games; instantiates and runs Quoridor.
•   Main – Program entry point (public static void main).


## Notes
-------------------------------------------------------------------------------------------------------------------------------
•   Implements a menu-driven game system allowing users to select between multiple games (Sliding Puzzle / Dots & Boxes).
•   Designed with Object-Oriented Programming principles:
•	BaseGame → blueprint for game logic.
•	Player → manages player/team data.
•	DotsAndBoxesGame → handles gameplay logic.
•	PuzzleView → manages visuals and user prompts.
•   Supports both two-player and two-team play modes.
•   Implements turn-based logic with automatic switching after each move, unless a player closes a box.
•   Detects and prevents invalid or duplicate moves, guiding players to make valid selections.
•   Displays real-time board updates and score tracking after every move.
•   At the end of the game:
•	Declares the winner (player/team with the most boxes).
•	Shows total wins and boxes claimed in the session.
•	Offers replay, game-switching, or exit options.

## How to compile and run
-----------------------------------------------------------------------------------------------------------------------------------
•   Save all the code in a file named Main.java.
•   Open a terminal/command prompt in the same directory.
•   Compile the code:Javac  Main.java
•   Run the program:java Main

## INPUT/OUTPUT EXAMPLE
------------------------------------------------------------------------------------------------------------------------------------
Welcome! This program lets you play either Sliding Puzzle or Dots & Boxes :

Choose a game to play :
  1) Sliding Puzzle
  2) Dots & Boxes
  3) Quoridor
  4) Quit
Enter which game to play 1/2/3 or to Quit Select option 4 : 3

Let's play Quoridor
Select board size: 5 for (mini board), 7 for (mid board), or 9 for (standard board).
Enter board size: 9
Do you want to play against AI? (Y for Yes/N for No):
> N
How many players will play the game? Enter 2 or 4: 2
Enter Player 1 name: Ankita
Choose a color:
  red
  green
  yellow
  blue
  magenta
  cyan
  white
Select color for Ankita: magenta
Enter Player 2 name: Priya
Choose a color:
  red
  green
  yellow
  blue
  magenta
  cyan
  white
Select color for Priya: cyan
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (0,4), walls left=10
Priya at (8,4), walls left=10
Ankita, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Down
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (1,4), walls left=10
Priya at (8,4), walls left=10
Priya, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Up
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (1,4), walls left=10
Priya at (7,4), walls left=10
Ankita, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Down
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (2,4), walls left=10
Priya at (7,4), walls left=10
Priya, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Up
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (2,4), walls left=10
Priya at (6,4), walls left=10
Ankita, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Down
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (3,4), walls left=10
Priya at (6,4), walls left=10
Priya, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Up
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (3,4), walls left=10
Priya at (5,4), walls left=10
Ankita, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Down
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (4,4), walls left=10
Priya at (5,4), walls left=10
Priya, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> WALL
Orientation H or V: H
Row to place wall: 7
Col to place wall: 4
Wall placed successfully.
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (4,4), walls left=10
Priya at (5,4), walls left=9
Ankita, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> Move
Direction (Up/Down/Left/Right): Down
Collision happened, thus moving ahead.
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (6,4), walls left=10
Priya at (5,4), walls left=9
Priya, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> WALL
Orientation H or V: H
Row to place wall: 7
Col to place wall: 3
Wall placed successfully.
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +===+===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (6,4), walls left=10
Priya at (5,4), walls left=8
Ankita, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> Wall
Orientation H or V: H
Row to place wall: 1
Col to place wall: 4
Wall placed successfully.
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +===+===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (6,4), walls left=9
Priya at (5,4), walls left=8
Priya, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Up
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +===+===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (6,4), walls left=9
Priya at (4,4), walls left=8
Ankita, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Down
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   A   .   .   .   . |
+   +   +   +===+===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (7,4), walls left=9
Priya at (4,4), walls left=8
Priya, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> Wall
Orientation H or V: V
Row to place wall: 7
Col to place wall: 3
Wall placed successfully.
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   . | A   .   .   .   . |
+   +   +   +===+===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (7,4), walls left=9
Priya at (4,4), walls left=7
Ankita, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Right
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   . | .   A   .   .   . |
+   +   +   +===+===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (7,5), walls left=9
Priya at (4,4), walls left=7
Priya, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): UP
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   . | .   A   .   .   . |
+   +   +   +===+===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (7,5), walls left=9
Priya at (3,4), walls left=7
Ankita, it's your turn.
Enter action: MOVE or WALL (or Q to quit round):
> MOVE
Direction (Up/Down/Left/Right): Down
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +===+   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   P   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   .   .   .   .   .   . |
+   +   +   +   +   +   +   +   +   +
| .   .   .   . | .   .   .   .   . |
+   +   +   +===+===+   +   +   +   +
| .   .   .   .   .   A   .   .   . |
+   +   +   +   +   +   +   +   +   +
Scoreboard / Status:
Ankita at (8,5), walls left=9
Priya at (3,4), walls left=7
Congratulations, Ankita! You reached the goal!
Do you wanna Play again = P, change game = C, or quit = Q?: Q

Summary of the Game :
Total rounds played: 1
Player Ankita - Wins: 1
Player Priya - Wins: 0
Thanks for playing!
