import java.io.*;

public class T3Model implements Serializable, IT3Model {
    private Player[] board;
    private Player currentPlayer = Player.X;
    private GameType gameType;

    public T3Model() {
        init();
    }

    // Reset the board for a new game
    @Override
    public void init() {
        board = new Player[9];
        for (int placement = 0; placement < board.length; placement++) {
            board[placement] = Player.NONE;
        }
        currentPlayer = Player.X;
    }

    @Override
    public boolean move(int row, int column) {
        int buttonNumber = (row * 3) + column;
        if (board[buttonNumber] == Player.NONE) {
            board[buttonNumber] = currentPlayer;
            nextTurn();
            return true;
        }

        return false;
    }

    public void nextTurn() {
        if (currentPlayer == Player.X)
            currentPlayer = Player.O;
        else
            currentPlayer = Player.X;
    }

    public Player getCell(int row, int column) {
        return board[(row * 3) + column];
    }

    // Who won the game? Returns X, O, or null if no winner yet
    @Override
    public Player getWinner() {
        if (getWinnerLogic(Player.X))
            return Player.X;
        if (getWinnerLogic(Player.O))
            return Player.O;
        return Player.NONE;
    }

    private boolean getWinnerLogic(Player player) {
        return
                //Horizontal
                (board[0] == player) && (board[1] == player) && (board[2] == player)
                || (board[3] == player) && (board[4] == player) && (board[5] == player)
                || (board[6] == player) && (board[7] == player) && (board[8] == player)
                //Vertical
                || (board[0] == player) && (board[3] == player) && (board[6] == player)
                || (board[1] == player) && (board[4] == player) && (board[7] == player)
                || (board[2] == player) && (board[5] == player) && (board[8] == player)
                //Diagonal
                || (board[0] == player) && (board[4] == player) && (board[8] == player)
                || (board[2] == player) && (board[4] == player) && (board[6] == player);
    }

    // Is the game over? (someone won OR board is full)
    @Override
    public boolean isGameOver() {
        return isBoardFull() || getWinner() != Player.NONE;
    }

    public boolean isBoardFull() {
        for (Player player : board) {
            if (player == Player.NONE)
                return false;
        }
        return true;
    }

    @Override
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    @Override
    public void startGame(GameType gameType) {
        this.gameType = gameType;
    }

    @Override
    public GameType getGameType() {
        return gameType;
    }

    @Override
    public void saveGame() {
        try (FileOutputStream fos = new FileOutputStream("savedGame.obj");
             BufferedOutputStream bos = new BufferedOutputStream(fos);
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {

            oos.writeObject(board);
            oos.writeObject(currentPlayer);
            oos.writeObject(gameType);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Player[] restoreGame() {
        try (FileInputStream fis = new FileInputStream("savedGame.obj");
             BufferedInputStream bis = new BufferedInputStream(fis);
             ObjectInputStream ois = new ObjectInputStream(bis)) {

            init();

            board = (Player[]) ois.readObject();
            currentPlayer = (Player) ois.readObject();
            gameType = (GameType) ois.readObject();

            return board;

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

}