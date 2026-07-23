import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    new TicTacToeGame(scanner).play();
                    break;
                case "2":
                    new MinesweeperGame(scanner).play();
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=============================");
        System.out.println("       JAVA GRID GAMES");
        System.out.println("=============================");
        System.out.println("1. Play Tic-Tac-Toe");
        System.out.println("2. Play Minesweeper");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }
}
