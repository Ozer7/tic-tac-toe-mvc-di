public class T3Launcher {

    public static void main(String[] args) {

        if (args.length == 0) {
            printUsage();
            return;
        }

        // Create the model ONCE — the same model is passed to whichever UI runs
        IT3Model model = new T3Model();

        switch (args[0].toLowerCase()) {
            case "buttons":
                new ButtonGUI(model);
                break;
            case "paint":
                new PaintGUI(model);
                break;
            case "console":
                new ConsoleUI(model);
                break;
            default:
                System.out.println("Unknown mode: " + args[0]);
                printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage: java T3Launcher [buttons | paint | console]");
        System.out.println("  buttons  - Play with a 3x3 grid of JButtons");
        System.out.println("  paint    - Play on a painted canvas with mouse input");
        System.out.println("  console  - Play in the terminal");
    }
}
