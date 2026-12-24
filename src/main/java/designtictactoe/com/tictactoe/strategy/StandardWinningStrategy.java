package designtictactoe.com.tictactoe.strategy;

import designtictactoe.com.tictactoe.model.Board;
import designtictactoe.com.tictactoe.model.Move;
import designtictactoe.com.tictactoe.model.Symbol;

public class StandardWinningStrategy
        implements WinningStrategy {

    @Override
    public boolean checkWinner(
            Board board,
            Move lastMove,
            Symbol symbol) {

        int row = lastMove.row();
        int col = lastMove.col();

        int size = board.getSize();

        // Check horizontal row
        boolean rowWin = true;

        for (int c = 0; c < size; c++) {
            if (board.getCell(row, c) != symbol) {
                rowWin = false;
                break;
            }
        }

        if (rowWin) {
            return true;
        }

        // Check vertical column
        boolean colWin = true;

        for (int r = 0; r < size; r++) {
            if (board.getCell(r, col) != symbol) {
                colWin = false;
                break;
            }
        }

        if (colWin) {
            return true;
        }

        // Check main diagonal
        if (row == col) {

            boolean diagonalWin = true;

            for (int i = 0; i < size; i++) {
                if (board.getCell(i, i) != symbol) {
                    diagonalWin = false;
                    break;
                }
            }

            if (diagonalWin) {
                return true;
            }
        }

        // Check anti-diagonal
        if (row + col == size - 1) {

            boolean antiDiagonalWin = true;

            for (int i = 0; i < size; i++) {
                if (board.getCell(i, size - 1 - i) != symbol) {
                    antiDiagonalWin = false;
                    break;
                }
            }

            if (antiDiagonalWin) {
                return true;
            }
        }

        return false;
    }
}
