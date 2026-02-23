import java.util.Scanner;

public class ConsoleUI {
    public static void main(String[] args) {
        T3Model model = new T3Model();
        new ConsoleUI(model);
    }

    private final IT3Model model;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(IT3Model model) {
        this.model = model;
        play();
    }

    private void play() {
        do {
            model.init();
            runGame();
        } while (askPlayAgain());
        System.out.println("Thanks for playing!");
    }

    private void runGame() {
        while (!model.isGameOver()) {
            printBoard();
            System.out.println("Turn for: " + model.getCurrentPlayer());
            getAndApplyMove();
        }
        printBoard();
        if (model.getWinner() == Player.NONE) {
            System.out.println("It's a tie!");
        } else {
            System.out.println("Player " + model.getWinner() + " wins!");
        }
    }

    private void getAndApplyMove() {
        while (true) {
            System.out.print("Enter move (e.g., A1): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() != 2) { System.out.println("Invalid. Try again."); continue; }

            int col = input.charAt(0) - 'A';  // 'A'→0, 'B'→1, 'C'→2
            int row = input.charAt(1) - '1';  // '1'→0, '2'→1, '3'→2

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Out of range. Use A-C and 1-3."); continue;
            }
            if (!model.move(row, col)) {
                System.out.println("Cell occupied. Try again."); continue;
            }
            break;
        }
    }

    private void printBoard() {
        // TODO: print the board using model.getCell(row, col)
        System.out.println("\n    A   B   C");
        for (int row = 0; row < 3; row++) {
            System.out.print((row + 1) + " | ");
            for (int col = 0; col < 3; col++) {
                Player p = model.getCell(row, col);
                System.out.print(p == Player.NONE ? " " : p.toString());
                if (col < 2) System.out.print(" | ");
            }
            System.out.println(" |");
        }
        System.out.println();
    }

    private boolean askPlayAgain() {
        System.out.print("Play again? (y/n): ");
        return scanner.nextLine().trim().equalsIgnoreCase("y");
    }
}