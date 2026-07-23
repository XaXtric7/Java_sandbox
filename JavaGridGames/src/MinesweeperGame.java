import java.util.Scanner;

public class MinesweeperGame {

    private Scanner scanner;

    public MinesweeperGame(Scanner scanner) {
        this.scanner = scanner;
    }

    public void play() {
        boolean playAgain = true;

        while (playAgain) {
            runSingleGame();

            System.out.print("Play again? (y/n): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            playAgain = answer.equals("y");
        }
    }

    private void runSingleGame() {
        System.out.println("\n=== Minesweeper ===");
        int[] difficulty = chooseDifficulty();
        int rows = difficulty[0];
        int cols = difficulty[1];
        int mines = difficulty[2];

        MinesweeperBoard board = new MinesweeperBoard(rows, cols, mines);
        boolean gameOver = false;
        boolean won = false;

        System.out.println("\nCommands: r <row> <col> to reveal, f <row> <col> to flag/unflag.");

        while (!gameOver) {
            board.printBoard();

            String[] action = readAction();
            String command = action[0];
            int row = Integer.parseInt(action[1]) - 1;
            int col = Integer.parseInt(action[2]) - 1;

            if (!board.isValidPosition(row, col)) {
                System.out.println("That position is off the board. Try again.");
                continue;
            }

            if (command.equals("f")) {
                board.toggleFlag(row, col);
            } else {
                boolean hitMine = board.revealCell(row, col);
                if (hitMine) {
                    board.revealAllMines();
                    board.printBoard();
                    System.out.println("BOOM! You hit a mine. Game over.");
                    gameOver = true;
                    continue;
                }
            }

            if (board.checkWin()) {
                board.printBoard();
                System.out.println("Congratulations, you cleared the board!");
                gameOver = true;
                won = true;
            }
        }

        if (!won && gameOver) {
            // Already printed the loss message above
        }
    }

    // Lets the player pick Easy / Medium / Hard, returning {rows, cols, mines}
    private int[] chooseDifficulty() {
        System.out.println("Choose a difficulty:");
        System.out.println("1. Easy   (9x9, 10 mines)");
        System.out.println("2. Medium (16x16, 40 mines)");
        System.out.println("3. Hard   (16x30, 99 mines)");

        int choice = readIntInRange("Enter choice (1-3): ", 1, 3);

        switch (choice) {
            case 1:
                return new int[]{9, 9, 10};
            case 2:
                return new int[]{16, 16, 40};
            case 3:
                return new int[]{16, 30, 99};
            default:
                return new int[]{9, 9, 10};
        }
    }

    // Reads a command like "r 3 4" or "f 2 2", re-prompting on bad input
    private String[] readAction() {
        while (true) {
            System.out.print("Enter action (r/f row col): ");
            String line = scanner.nextLine().trim().toLowerCase();
            String[] parts = line.split("\\s+");

            if (parts.length != 3) {
                System.out.println("Please enter in the form: r 3 4");
                continue;
            }

            String command = parts[0];
            if (!command.equals("r") && !command.equals("f")) {
                System.out.println("Command must be 'r' (reveal) or 'f' (flag).");
                continue;
            }

            try {
                Integer.parseInt(parts[1]);
                Integer.parseInt(parts[2]);
            } catch (NumberFormatException e) {
                System.out.println("Row and column must be numbers.");
                continue;
            }

            return parts;
        }
    }

    private int readIntInRange(String prompt, int min, int max) {
        int value = -1;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    valid = true;
                } else {
                    System.out.println("Enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }

        return value;
    }
}
