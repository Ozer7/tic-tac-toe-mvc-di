import javax.swing.*;

public class T3Launcher {

    public static void main(String[] args) {

        if (args.length == 0) {
            invalidInputFeedback();
            return;
        }

        IT3Model model = new T3Model();

        if (args[0].equalsIgnoreCase("buttons"))
            new ButtonGUI(model);

        else if (args[0].equalsIgnoreCase("paint")) {
            JFrame frame = new JFrame("Tic Tac Toe");
            frame.add(new Paint(model));
            frame.setSize(450, 450);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }

        else if (args[0].equalsIgnoreCase("console"))
            new Console(model);

        else
            invalidInputFeedback();
    }

    private static void invalidInputFeedback() {
        System.out.println("Please enter a valid command:");
        System.out.println("java T3Launcher buttons");
        System.out.println("java T3Launcher paint");
        System.out.println("java T3Launcher console");
    }
}