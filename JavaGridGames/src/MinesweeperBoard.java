import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Random;

public class MinesweeperBoard {

    private Cell[][] board;
    private int rows;
    private int cols;
    private int mineCount;

    public MinesweeperBoard(int rows, int cols, int mineCount) {
        this.rows = rows;
        this.cols = cols;
        this.mineCount = mineCount;

        board = new Cell[rows][cols];
        createBoard();
        placeMines();
        calculateAdjacentMines();
    }

    // Fill the grid with fresh, empty cells
    private void createBoard() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                board[r][c] = new Cell();
            }
        }
    }

    // Randomly place mines around the grid
    private void placeMines() {
        Random random = new Random();
        int placed = 0;

        while (placed < mineCount) {
            int r = random.nextInt(rows);
            int c = random.nextInt(cols);

            if (!board[r][c].isMine) {
                board[r][c].isMine = true;
                placed++;
            }
        }
    }

    // For every non-mine cell, count how many of its 8 neighbors are mines
    private void calculateAdjacentMines() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!board[r][c].isMine) {
                    board[r][c].adjacentMines = countNeighborMines(r, c);
                }
            }
        }
    }

    private int countNeighborMines(int row, int col) {
        int count = 0;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }
                int nr = row + dr;
                int nc = col + dc;
                if (isValidPosition(nr, nc) && board[nr][nc].isMine) {
                    count++;
                }
            }
        }

        return count;
    }

    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    // Reveal a cell. If it has zero adjacent mines, flood-fill outward using BFS.
    // Returns true if the revealed cell was a mine (game over).
    public boolean revealCell(int row, int col) {
        if (!isValidPosition(row, col)) {
            return false;
        }

        Cell cell = board[row][col];

        if (cell.isFlagged || cell.isRevealed) {
            return false;
        }

        if (cell.isMine) {
            cell.isRevealed = true;
            return true;
        }

        // BFS flood-fill starting from this cell
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{row, col});
        cell.isRevealed = true;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int cr = current[0];
            int cc = current[1];
            Cell currentCell = board[cr][cc];

            // Only keep expanding outward from cells with no adjacent mines
            if (currentCell.adjacentMines == 0) {
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) {
                            continue;
                        }
                        int nr = cr + dr;
                        int nc = cc + dc;

                        if (isValidPosition(nr, nc)) {
                            Cell neighbor = board[nr][nc];
                            if (!neighbor.isRevealed && !neighbor.isFlagged && !neighbor.isMine) {
                                neighbor.isRevealed = true;
                                queue.add(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    // Toggle a flag on an unrevealed cell
    public void toggleFlag(int row, int col) {
        if (!isValidPosition(row, col)) {
            return;
        }
        Cell cell = board[row][col];
        if (!cell.isRevealed) {
            cell.isFlagged = !cell.isFlagged;
        }
    }

    // Player wins once every non-mine cell has been revealed
    public boolean checkWin() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Cell cell = board[r][c];
                if (!cell.isMine && !cell.isRevealed) {
                    return false;
                }
            }
        }
        return true;
    }

    // Reveal every mine (used when the game is lost)
    public void revealAllMines() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c].isMine) {
                    board[r][c].isRevealed = true;
                }
            }
        }
    }

    // Print the board. Set showMines to true to reveal all mines (e.g. game over).
    public void printBoard() {
        // Column headers
        System.out.print("    ");
        for (int c = 0; c < cols; c++) {
            System.out.printf("%2d ", c + 1);
        }
        System.out.println();

        for (int r = 0; r < rows; r++) {
            System.out.printf("%2d  ", r + 1);
            for (int c = 0; c < cols; c++) {
                System.out.print(getCellDisplay(r, c) + "  ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private String getCellDisplay(int row, int col) {
        Cell cell = board[row][col];

        if (cell.isFlagged) {
            return "F";
        }
        if (!cell.isRevealed) {
            return "#";
        }
        if (cell.isMine) {
            return "*";
        }
        if (cell.adjacentMines == 0) {
            return " ";
        }
        return String.valueOf(cell.adjacentMines);
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }
}
