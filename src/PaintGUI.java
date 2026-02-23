import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PaintGUI extends JFrame {
    public static void main(String[] args) {
        T3Model model = new T3Model();
        new PaintGUI(model);
    }

    public PaintGUI(IT3Model model) {
        setTitle("Tic-Tac-Toe (Paint)");
        add(new BoardPanel(model));
        setSize(450, 450);                        // square initial size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}

class BoardPanel extends JPanel {

    private final IT3Model model;

    public BoardPanel(IT3Model model) {
        this.model = model;

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (model.isGameOver()) return;

                Dimension dim = getSize();
                int cellW = dim.width  / 3;
                int cellH = dim.height / 3;

                int col = e.getX() / cellW;   // 0, 1, or 2
                int row = e.getY() / cellH;   // 0, 1, or 2

                // Guard: clicks on the border edge can exceed index 2
                if (row > 2) row = 2;
                if (col > 2) col = 2;

                if (model.move(row, col)) {
                    repaint();                  // triggers paint() with new board state
                    checkGameOver();
                }
            }
        });
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Dimension dim = getSize();
        int w = dim.width;
        int h = dim.height;

        // ── Draw grid lines ──────────────────────────────────
        g.setColor(Color.DARK_GRAY);

        g.drawLine(w/3,   0, w/3,   h);   // vertical line 1
        g.drawLine(w*2/3, 0, w*2/3, h);   // vertical line 2
        g.drawLine(0, h/3,   w, h/3);   // horizontal line 1
        g.drawLine(0, h*2/3, w, h*2/3); // horizontal line 2

        // ── Draw X's and O's ─────────────────────────────────
        int cellW = w / 3;
        int cellH = h / 3;
        int margin = Math.min(cellW, cellH) / 6;   // padding inside each cell

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                int x1 = col * cellW + margin;
                int y1 = row * cellH + margin;
                int x2 = (col + 1) * cellW - margin;
                int y2 = (row + 1) * cellH - margin;

                Player p = model.getCell(row, col);

                if (p == Player.X) {
                    g.setColor(Color.BLUE);
                    g.drawLine(x1, y1, x2, y2);   // diagonal ↘
                    g.drawLine(x2, y1, x1, y2);   // diagonal ↙ → makes an X

                } else if (p == Player.O) {
                    g.setColor(Color.RED);
                    // drawOval(x, y, width, height) — x,y is top-left of bounding box
                    g.drawOval(x1, y1, x2 - x1, y2 - y1);
                }
            }
        }
    }

    private void checkGameOver() {
        if (!model.isGameOver()) return;
        String msg = model.getWinner() == Player.NONE ? "It's a tie!"
                : "Player " + model.getWinner() + " wins!";
        int again = JOptionPane.showConfirmDialog(
                this, msg + "\nPlay again?", "Game Over",
                JOptionPane.YES_NO_OPTION
        );
        if (again == JOptionPane.YES_OPTION) {
            model.init();
            repaint();
        } else {
            System.exit(0);
        }
    }
}
