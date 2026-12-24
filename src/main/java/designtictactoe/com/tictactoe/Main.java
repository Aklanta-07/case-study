package designtictactoe.com.tictactoe;

import designtictactoe.com.tictactoe.controller.GameController;
import designtictactoe.com.tictactoe.model.Board;
import designtictactoe.com.tictactoe.model.Game;
import designtictactoe.com.tictactoe.model.Player;
import designtictactoe.com.tictactoe.model.Symbol;
import designtictactoe.com.tictactoe.strategy.StandardWinningStrategy;
import designtictactoe.com.tictactoe.strategy.WinningStrategy;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create players
        Player player1 = new Player(
                "P1", "Player 1", Symbol.X
        );

        Player player2 = new Player(
                "P2", "Player 2", Symbol.O
        );

        // Create board
        Board board = new Board(3);

        // Create winning strategy
        WinningStrategy strategy =
                new StandardWinningStrategy();

        // Create game
        Game game = new Game(
                List.of(player1, player2),
                board,
                strategy
        );

        // Start controller
        GameController controller =
                new GameController(game, scanner);

        controller.start();

        scanner.close();
    }
}