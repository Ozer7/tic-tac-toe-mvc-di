public interface IT3Model {
    // Reset the board for a new game
    void init();

    boolean move(int row, int column);

    Player getCell(int row, int column);

    // Who won the game? Returns X, O, or null if no winner yet
    Player getWinner();

    int getXWins();

    int getOWins();

    public int[] getWinningCells();

    // Is the game over? (someone won OR board is full)
    boolean isGameOver();

    Player getCurrentPlayer();

    void startGame(GameType gameType);

    GameType getGameType();

    void saveGame();

    Player[] restoreGame();
}
