import java.util.Scanner;

public class TicTacToeGame {

    private Scanner scanner;

    public TicTacToeGame(Scanner scanner) {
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
        TicTacToeBoard board = new TicTacToeBoard();
        char currentPlayer = 'X';
        boolean gameOver = false;

        System.out.println("\n=== Tic-Tac-Toe ===");
        System.out.println("Players take turns entering row and column (1-3).");
        board.printBoard();

        while (!gameOver) {
            System.out.println("Player " + currentPlayer + "'s turn");

            int row = -1;
            int col = -1;
            boolean validInput = false;

            // Keep asking until we get a valid move
            while (!validInput) {
                int[] move = readMove();
                row = move[0];
                col = move[1];

                if (board.isValidMove(row, col)) {
                    validInput = true;
                } else {
                    System.out.println("Invalid move. Try again.");
                }
            }

            board.placeMove(row, col, currentPlayer);
            board.printBoard();

            if (board.checkWin(currentPlayer)) {
                System.out.println("Player " + currentPlayer + " wins!");
                gameOver = true;
            } else if (board.isFull()) {
                System.out.println("It's a draw!");
                gameOver = true;
            } else {
                // Switch player
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    // Reads a row and column from the user, converting from 1-based to 0-based indexing
    private int[] readMove() {
        int row = -1;
        int col = -1;

        row = readIntInRange("Enter row (1-3): ") - 1;
        col = readIntInRange("Enter column (1-3): ") - 1;

        return new int[]{row, col};
    }

    // Safely reads an integer, re-prompting on bad input
    private int readIntInRange(String prompt) {
        int value = -1;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                value = Integer.parseInt(line);
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }

        return value;
    }
}
