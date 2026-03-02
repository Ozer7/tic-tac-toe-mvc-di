import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Paint extends JPanel {
    private IT3Model model;

    public Paint(IT3Model model) {
        this.model = model;

        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int cellNumber = getWidth() / 3;

                int column = e.getX() / cellNumber;
                int row = e.getY() / cellNumber;

                model.move(row, column);
                repaint();

                if (model.isGameOver()) {
                    gameOver(model);
                }
            }
        });
    }

    public void paintComponent(Graphics paint) {
        super.paintComponent(paint);

        int width = getWidth();
        int height = getHeight();

        int cellWidth = width / 3;
        int cellHeight = height / 3;

        paintGrid(paint, width, cellWidth, height, cellHeight);

        paint.drawString("X Wins: " + model.getXWins() + "   O Wins: " + model.getOWins(), 160, 20);

        if (model.isGameOver()) {
            highlightWinningCells(paint, cellWidth, cellHeight);
        }

        paintXO(paint, cellWidth, cellHeight);
    }

    private void gameOver(IT3Model model) {
        String msg;
        if (model.getWinner() == Player.NONE)
            msg = "It's a Tie!";
        else
            msg = "Winner is Player " + model.getWinner();

        int options = JOptionPane.showConfirmDialog(
                Paint.this,
                msg + "\nPlay again?",
                "Game Over",
                JOptionPane.YES_NO_OPTION);

        if (options == JOptionPane.YES_OPTION) {
            model.init();
            repaint();
        } else {
            System.exit(0);
        }
    }

    private void highlightWinningCells(Graphics paint, int cellWidth, int cellHeight) {
        int[] winningCells = model.getWinningCells();
        if (winningCells != null) {
            paint.setColor(Color.GREEN);

            for (int cells : winningCells) {
                int row = cells / 3;
                int column = cells % 3;

                int x = column * cellWidth;
                int y = row * cellHeight;

                paint.fillRect(x, y, cellWidth, cellHeight);
            }

            paint.setColor(Color.YELLOW);

            int first = winningCells[0];
            int last = winningCells[2];

            int row1 = (first / 3) * cellHeight + cellHeight / 2;
            int column1 = (first % 3) * cellWidth + cellWidth / 2;
            int row2 = (last / 3) * cellHeight + cellHeight / 2;
            int column2 = (last % 3) * cellWidth + cellWidth / 2;

            paint.drawLine(column1, row1, column2, row2);
        }
    }

    private void paintXO(Graphics paint, int cellWidth, int cellHeight) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                Player p = model.getCell(row, column);

                int xCell = column * cellWidth;
                int yCell = row * cellHeight;

                if (p == Player.X) {
                    paint.drawLine(xCell, yCell, xCell + cellWidth, yCell + cellHeight);
                    paint.drawLine(xCell + cellWidth, yCell, xCell, yCell + cellHeight);

                } else if (p == Player.O) {
                    paint.drawOval(xCell, yCell, cellWidth, cellHeight);
                }
            }
        }
    }

    private static void paintGrid(Graphics paint, int width, int cellWidth, int height, int cellHeight) {
        paint.drawLine(cellWidth, 0, cellWidth, height);
        paint.drawLine(cellWidth * 2, 0, cellWidth * 2, height);
        paint.drawLine(0, cellHeight, width, cellHeight);
        paint.drawLine(0, cellHeight * 2, width, cellHeight * 2);
    }
}