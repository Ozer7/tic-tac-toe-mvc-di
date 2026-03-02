import java.util.Scanner;

public class Console {
    private IT3Model model;
    private Scanner scanner = new Scanner(System.in);

    public Console(IT3Model model) {
        this.model = model;

        boolean playAgain = true;
        do {
            model.init();

            while (!model.isGameOver()) {
                printBoard(model);
                makeMove(model);
            }
            //Final board
            playAgain = isPlayAgain(model);
        } while (playAgain);
    }


    private static void printBoard(IT3Model model) {
        System.out.println("\n  A B C");

        for (int row = 0; row < 3; row++) {
            System.out.print((row + 1) + " ");

            for (int column = 0; column < 3; column++) {
                Player player = model.getCell(row, column);
                System.out.print((player == Player.NONE ? "-" : player) + " ");
            }
            System.out.println();
        }
    }

    private void makeMove(IT3Model model) {
        System.out.println("Player " + model.getCurrentPlayer() + "'s turn");
        System.out.print("Enter move (A1 - C3): ");

        String move = scanner.nextLine().toUpperCase();

        if (move.length() != 2) return;

        int col = move.charAt(0) - 'A';
        int row = move.charAt(1) - '1';

        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            model.move(row, col);
        }
    }

    private boolean isPlayAgain(IT3Model model) {
        printBoard(model);

        System.out.println("Game Over!");

        if (model.getWinner() == Player.NONE)
            System.out.println("It's a tie!");
        else
            System.out.println("Winner is Player " + model.getWinner());

        System.out.print("Play again? (Y/N): ");
        return scanner.nextLine().equalsIgnoreCase("Y");
    }
}