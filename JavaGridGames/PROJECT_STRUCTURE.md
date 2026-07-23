# Project Structure

```text
JavaGridGames/
│
├── src/
│   ├── Main.java             # Entry point, main menu
│   ├── TicTacToeGame.java    # Tic-Tac-Toe game loop / turns / input
│   ├── TicTacToeBoard.java   # Tic-Tac-Toe 3x3 board logic
│   ├── MinesweeperGame.java  # Minesweeper game loop / actions
│   ├── MinesweeperBoard.java # Minesweeper grid logic (mines, BFS reveal)
│   └── Cell.java             # Single Minesweeper cell (mine/revealed/flagged)
│
├── README.md
├── PROJECT_STRUCTURE.md
└── .gitignore
```

## Architecture

```text
Main
 │
 ├───────────────┐
 ▼               ▼
TicTacToe      Minesweeper
 │               │
 ▼               ▼
Game            Game
 │               │
 ▼               ▼
Board          Board
                 │
                 ▼
                Cell
```

Each class has one responsibility: `Main` handles the top-level menu,
each `*Game` class drives a single game's loop and input, and each
`*Board`/`Cell` class owns that game's state and rules.
