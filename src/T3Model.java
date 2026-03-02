import java.io.*;

public class T3Model implements Serializable, IT3Model {
    private Player[] board;
    private Player currentPlayer = Player.X;
    private GameType gameType;

    private int xWins = 0;
    private int oWins = 0;

    public int[] winningCells = null;

    public T3Model() {
        init();
    }

    // I Decided to track the wins for the games,
    // So that the players can play multiple games and see
    // Who is winning after every game ends.
    @Override
    public int getXWins() {
        return xWins;
    }

    @Override
    public int getOWins() {
        return oWins;
    }

    @Override
    public int[] getWinningCells() {
        return winningCells;
    }

    // Reset the board for a new game
    @Override
    public void init() {
        board = new Player[9];
        for (int placement = 0; placement < board.length; placement++) {
            board[placement] = Player.NONE;
        }
        currentPlayer = Player.X;

        winningCells = null;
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
        if (getWinnerLogic(Player.X)) {
            return Player.X;
        }
        if (getWinnerLogic(Player.O)) {
            return Player.O;
        }
        return Player.NONE;
    }

    private boolean getWinnerLogic(Player player) {
                //Horizontal
        if ((board[0] == player) && (board[1] == player) && (board[2] == player)){
            winningCells = new int[]{0, 1, 2};
            return true;
        }
        if ((board[3] == player) && (board[4] == player) && (board[5] == player)){
            winningCells = new int[]{3, 4, 5};
            return true;
        }
        if ((board[6] == player) && (board[7] == player) && (board[8] == player)){
            winningCells = new int[]{6, 7, 8};
            return true;
        }
                //Vertical
        if ((board[0] == player) && (board[3] == player) && (board[6] == player)){
            winningCells = new int[]{0, 3, 6};
            return true;
        }
        if ((board[1] == player) && (board[4] == player) && (board[7] == player)){
            winningCells = new int[]{1, 4, 7};
            return true;
        }
        if ((board[2] == player) && (board[5] == player) && (board[8] == player)){
            winningCells = new int[]{2, 5, 8};
            return true;
        }
                //Diagonal
        if ((board[0] == player) && (board[4] == player) && (board[8] == player)){
            winningCells = new int[]{0, 4, 8};
            return true;
        }
        if ((board[2] == player) && (board[4] == player) && (board[6] == player)) {
            winningCells = new int[]{2, 4, 6};
            return true;
        }
        return false;
    }

    // Is the game over? (someone won OR board is full)
    @Override
    public boolean isGameOver() {
        if (isBoardFull() || getWinner() != Player.NONE){
            if(getWinnerLogic(Player.O)) {
                oWins++;
            }
            else if(getWinnerLogic(Player.X)) {
                xWins++;
            }
            return true;
        }
        return false;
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