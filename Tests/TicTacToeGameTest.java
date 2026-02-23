import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TicTacToeGameTest {
    T3Model model = new T3Model();

    @Test
    void move() {
        assertTrue(model.move(0, 1));
        assertTrue(model.move(0, 2));

        //move at spot that was already used
        assertTrue(!model.move(0, 2));
    }

    @Test
    void getWinnerHorizontal() {
        model.move(0, 0); //X
        model.move(2, 0); //O
        model.move(0, 1); //X
        model.move(2, 1); //O
        model.move(0, 2); //X

        assertEquals(Player.X, model.getWinner());
    }

    @Test
    void getWinnerVertical() {
        model.move(0, 0); //X
        model.move(0, 1); //O
        model.move(1, 0); //X
        model.move(1, 1); //O
        model.move(2, 0); //X

        assertEquals(Player.X, model.getWinner());
    }

    @Test
    void getWinnerDiagonal() {
        model.move(0, 0); //X
        model.move(0, 2); //O
        model.move(0, 1); //X
        model.move(1, 1); //O
        model.move(1, 0); //X
        model.move(2, 0); //O

        assertEquals(Player.O, model.getWinner());
    }


    @Test
    void getWinnerTie() {
        model.move(0, 0); //X
        model.move(0, 2); //O
        model.move(0, 1); //X
        model.move(1, 0); //O
        model.move(1, 2); //X
        model.move(1, 1); //O
        model.move(2, 0); //X
        model.move(2, 1); //O
        model.move(2, 2); //X

        assertEquals(Player.NONE, model.getWinner());
    }

    @Test
    void isGameOver() {
        model.move(0, 0); //X
        model.move(2, 0); //O
        model.move(0, 1); //X

        assertTrue(! model.isGameOver());

        model.move(2, 1); //O
        model.move(0, 2); //X

        assertTrue(model.isGameOver());
    }

    @Test
    void isBoardFull() {
        model.move(0, 0); //X
        model.move(0, 2); //O
        model.move(0, 1); //X
        model.move(1, 0); //O
        model.move(1, 2); //X
        model.move(1, 1); //O

        assertTrue(! model.isBoardFull());

        model.move(2, 0); //X
        model.move(2, 1); //O
        model.move(2, 2); //X

        assertTrue(model.isBoardFull());
    }

    @Test
    void getCurrentPlayerAndNextTurn() {
        assertEquals(Player.X, model.getCurrentPlayer());
        model.nextTurn();
        assertEquals(Player.O, model.getCurrentPlayer());
    }

    @Test
    void setGameType() {
        model.startGame(GameType.Computer);

        assertEquals(GameType.Computer, model.getGameType());
    }


    @Test
    void saveAndRestore() {
        model.startGame(GameType.Computer);
        model.move(0, 0); //X
        model.move(0, 1); //O
        model.move(0, 2); //X

        model.saveGame();
        model.init();
        Player[] board = model.restoreGame();

        assertEquals(Player.X, board[0]);
        assertEquals(Player.O, board[1]);
        assertEquals(Player.X, board[2]);

        assertEquals(GameType.Computer, model.getGameType());
        assertEquals(Player.O, model.getCurrentPlayer());

    }

    @Test
    void getCell(){
        assertEquals(Player.NONE, model.getCell(0, 0));

        model.move(0, 0); //X
        assertEquals(Player.X, model.getCell(0, 0));
    }
}
