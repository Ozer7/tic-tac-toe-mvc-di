import javax.swing.*;
import java.awt.*;
import java.util.Random;

class ButtonGUI extends JFrame {
    private IT3Model model;
    private JButton[] buttons = new JButton[9];
    private JLabel statusBar = new JLabel("Status");
    private JCheckBox computerOpponentCB = new JCheckBox("Computer Opponent");
    private JButton saveGameButton = new JButton("Save");
    private JButton restoreGameButton = new JButton("Restore");

    public ButtonGUI(IT3Model model) {
        this.model = model;
        //JFrame
        this.setTitle("Tic Tac Toe");
        this.setSize(660, 690);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        this.add(new ButtonPanel(), BorderLayout.NORTH);
        this.add(new GamePanel(), BorderLayout.CENTER);

        statusBar.setText("Player " + model.getCurrentPlayer() + "'s Turn");
        statusBar.setFont(new Font("Monospaced", Font.BOLD, 25));
        this.add(statusBar, BorderLayout.SOUTH);


        this.setVisible(true);

    }

    class ButtonPanel extends JPanel {
        public ButtonPanel() {
            //New Game Button
            setLayout(new FlowLayout());
            JButton newGameButton = new JButton("New Game");
            newGameButton.setFont(new Font("Monospaced", Font.BOLD, 20));
            this.add(newGameButton);

            //New Game button logic
            newGameButton.addActionListener(e -> {
                //Reset Model
                model.init();

                //Reset Buttons
                for (JButton button : buttons) {
                    button.setText("");
                    button.setEnabled(true);
                    button.setBackground(null);
                }

                //Reset Status Bar
                statusBar.setText("X Wins: " + model.getXWins() + "   O Wins: " + model.getOWins());

                //Reset Computer Opponent Option
                computerOpponentCB.setEnabled(true);
            });

            //Save Game
            saveGameButton.setFont(new Font("Monospaced", Font.BOLD, 20));
            this.add(saveGameButton);
            saveGameButton.addActionListener(e -> {
                model.saveGame();
            });

            //Restore Game
            restoreGameButton.setFont(new Font("Monospaced", Font.BOLD, 20));
            this.add(restoreGameButton);
            restoreGameButton.addActionListener(e -> {
                //Restore model with old game
                Player[] board = model.restoreGame();

                //Reset Buttons
                for (int j = 0; j < buttons.length; j++) {
                    buttons[j].setEnabled(true);
                    buttons[j].setText("");
                    if (board[j] != Player.NONE) {
                        buttons[j].setText(board[j].toString());
                        computerOpponentCB.setEnabled(false);
                    }
                }

                //Reset Status Bar
                statusBar.setText("Player " + model.getCurrentPlayer() + "'s Turn");

                //Reset game type
                computerOpponentCB.setSelected(model.getGameType() == GameType.Computer);
            });

            //Computer Opponent CheckBox
            computerOpponentCB.setFont(new Font("Monospaced", Font.BOLD, 20));
            this.add(computerOpponentCB);
            computerOpponentCB.addActionListener(e -> {
                model.startGame(computerOpponentCB.isSelected() ? GameType.Computer : GameType.Human);
            });
        }
    }

    boolean isPlayerMoved = false;
    class GamePanel extends JPanel {
        public GamePanel() {
            setLayout(new GridLayout(3, 3, 5, 5));
            //T3 button logic
            for (int i = 0; i < 9; i++) {
                JButton button = new JButton();
                button.setFont(new Font("Monospaced", Font.BOLD, 250));

                //Track where button is
                buttons[i] = button;
                this.add(button);

                button.addActionListener(e -> {
                    JButton clickedButton = (JButton) e.getSource();

                    //Get the clicked button
                    int buttonNumber = 0;
                    for (int j = 0; j < buttons.length; j++) {
                        if (buttons[j] == clickedButton)
                            buttonNumber = j;
                    }

                    //Make Move
                    String currentPlayer = String.valueOf(model.getCurrentPlayer());
                    int row = buttonNumber / 3;
                    int column = buttonNumber % 3;

                    if (model.move(row , column)) {
                        clickedButton.setText(currentPlayer);
                        isPlayerMoved = true;
                    }

                    //Status Bar next player
                    statusBar.setText("Player " + model.getCurrentPlayer() + "'s Turn");


                    //Computer Opponent Settings
                    computerOpponentCB.setEnabled(false);

                    if (isPlayerMoved && model.getGameType() == GameType.Computer && !model.isGameOver()) {
                        boolean isComputerPlayed = false;
                        int computerRowPlacement;
                        int computerColumnPlacement;
                        String computerPlayer = String.valueOf(model.getCurrentPlayer());

                        do {
                            computerRowPlacement = new Random().nextInt(3);
                            computerColumnPlacement = new Random().nextInt(3);

                            if (model.move(computerRowPlacement , computerColumnPlacement)) {
                                int buttonPlacement = (computerRowPlacement * 3) + computerColumnPlacement;
                                buttons[buttonPlacement].setText(computerPlayer);
                                isComputerPlayed = true;
                                isPlayerMoved = false;
                            }

                            //Status Bar next player
                            statusBar.setText("Player " + model.getCurrentPlayer() + "'s Turn");
                        } while (!isComputerPlayed);
                    }


                    //Game Over
                    String winner = String.valueOf(model.getWinner());
                    if (model.isGameOver()) {
                        if (winner.equals("NONE"))
                            statusBar.setText("It's a tie! Press NEW GAME to start over.");
                        else
                            statusBar.setText("The winner is Player " + winner);

                        for (buttonNumber = 0; buttonNumber < buttons.length; buttonNumber++) {
                            JButton selectedButton = buttons[buttonNumber];
                            selectedButton.setEnabled(false);
                        }

                        int[] winningCells = model.getWinningCells();
                        if (winningCells != null) {
                            for (int cells : winningCells) {
                                buttons[cells].setBackground(Color.GREEN);
                            }
                        }

                        //Allow Computer Opponent Selection
                        computerOpponentCB.setEnabled(true);
                    }
                });
            }
        }
    }
}