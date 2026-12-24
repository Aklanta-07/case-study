package designtictactoe.com.tictactoe.model;

import designtictactoe.com.tictactoe.strategy.WinningStrategy;

import java.util.List;

public class Game {

    private final Board board;
    private final List<Player> players;
    private final WinningStrategy winningStrategy;

    private Player currentPlayer;
    private Player winner;
    private GameStatus status;

    public Game(
            List<Player> players,
            Board board,
            WinningStrategy winningStrategy) {

        if (players == null || players.size() != 2) {
            throw new IllegalArgumentException(
                    "Exactly two players are required"
            );
        }

        if (board == null || winningStrategy == null) {
            throw new IllegalArgumentException(
                    "Board and strategy are required"
            );
        }

        Player player1 = players.get(0);
        Player player2 = players.get(1);

        if (player1 == null || player2 == null) {
            throw new IllegalArgumentException(
                    "Players cannot be null"
            );
        }

        if (player1.getSymbol() == player2.getSymbol()) {
            throw new IllegalArgumentException(
                    "Players must have different symbols"
            );
        }

        if (player1.getSymbol() != Symbol.X ||
                player2.getSymbol() != Symbol.O) {
            throw new IllegalArgumentException(
                    "Player 1 must be X and Player 2 must be O"
            );
        }

        this.players = List.copyOf(players);
        this.board = board;
        this.winningStrategy = winningStrategy;

        start();
    }

    public void start() {
        board.reset();
        currentPlayer = players.get(0);
        winner = null;
        status = GameStatus.IN_PROGRESS;
    }

    public boolean makeMove(Move move) {

        // 1. Check whether game is active
        if (status != GameStatus.IN_PROGRESS) {
            return false;
        }

        if (move == null) {
            return false;
        }

        int row = move.row();
        int col = move.col();

        // 2. Validate position
        if (!board.isValidPosition(row, col)) {
            return false;
        }

        // 3. Place current player's symbol
        boolean placed = board.placeSymbol(
                row,
                col,
                currentPlayer.getSymbol()
        );

        if (!placed) {
            return false;
        }

        // 4. Check winner
        if (winningStrategy.checkWinner(
                board,
                move,
                currentPlayer.getSymbol())) {

            winner = currentPlayer;
            status = GameStatus.WON;
            return true;
        }

        // 5. Check draw
        if (board.isFull()) {
            status = GameStatus.DRAW;
            return true;
        }

        // 6. Switch player
        switchPlayer();

        return true;
    }

    private void switchPlayer() {

        currentPlayer = currentPlayer == players.get(0)
                ? players.get(1)
                : players.get(0);
    }

    public void restart() {
        start();
    }

    public GameStatus getStatus() {
        return status;
    }

    public Player getWinner() {
        return winner;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Board getBoard() {
        return board;
    }
}
