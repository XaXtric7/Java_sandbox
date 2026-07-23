# Java Grid Games

A console-based Java project with two classic 2D grid games: **Tic-Tac-Toe** and **Minesweeper**.

## How to Run

Requires a JDK (Java 11+).

```bash
cd src
javac *.java
java Main
```

## Games

### Tic-Tac-Toe
- Two-player, 3x3 grid
- Enter row and column (1-3) when prompted
- Detects wins (rows, columns, diagonals) and draws

### Minesweeper
- Choose Easy (9x9, 10 mines), Medium (16x16, 40 mines), or Hard (16x30, 99 mines)
- Commands:
  - `r <row> <col>` — reveal a cell
  - `f <row> <col>` — flag/unflag a cell
- Revealing a cell with 0 adjacent mines automatically floods open the
  surrounding empty area (BFS)
- Win by revealing every non-mine cell; hitting a mine ends the game

## Project Structure

See [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md).

## Concepts Practiced

- Java basics: variables, loops, methods, `Scanner` input
- 2D arrays (`char[][]`, `Cell[][]`)
- OOP: classes, constructors, encapsulation
- Data structures: `ArrayDeque`/`Queue`
- Algorithms: BFS grid traversal, neighbor/boundary checking, randomization
