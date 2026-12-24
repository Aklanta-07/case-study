package designtictactoe.com.tictactoe.strategy;

import designtictactoe.com.tictactoe.model.Board;
import designtictactoe.com.tictactoe.model.Move;
import designtictactoe.com.tictactoe.model.Symbol;

public interface WinningStrategy {

    boolean checkWinner(
            Board board,
            Move lastMove,
            Symbol symbol
    );
}
