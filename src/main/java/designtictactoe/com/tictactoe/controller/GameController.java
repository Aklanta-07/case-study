package designtictactoe.com.tictactoe.controller;

import designtictactoe.com.tictactoe.model.Game;
import designtictactoe.com.tictactoe.model.GameStatus;
import designtictactoe.com.tictactoe.model.Move;

import java.util.Scanner;

public class GameController {

    private final Game game;
    private final Scanner scanner;

    public GameController(Game game, Scanner scanner) {
        this.game = game;
        this.scanner = scanner;
    }

    public void start() {

        boolean playAgain = true;

        while (playAgain) {

            playGame();

            System.out.print("Play again? (yes/no): ");

            String choice = scanner.nextLine()
                    .trim()
                    .toLowerCase();

            playAgain = choice.equals("yes");

            if (playAgain) {
                game.restart();
            }
        }

        System.out.println("Thanks for playing!");
    }

    private void playGame() {

        while (game.getStatus() == GameStatus.IN_PROGRESS) {

            System.out.println("\nCurrent Board:");
            game.getBoard().display();

            System.out.println(
                    "\n" + game.getCurrentPlayer().getName()
                            + "'s turn ("
                            + game.getCurrentPlayer().getSymbol() + ")"
            );

            Move move = readMove();

            if (!game.makeMove(move)) {
                System.out.println(
                        "Invalid move! Try again."
                );
            }
        }

        System.out.println("\nFinal Board:");
        game.getBoard().display();

        displayResult();
    }

    private Move readMove() {

        while (true) {

            try {
                System.out.print("Enter row and column (0-2): ");

                String input = scanner.nextLine().trim();

                String[] values = input.split("\\s+");

                if (values.length != 2) {
                    System.out.println(
                            "Enter exactly two numbers."
                    );
                    continue;
                }

                int row = Integer.parseInt(values[0]);
                int col = Integer.parseInt(values[1]);

                return new Move(row, col);

            } catch (NumberFormatException ex) {

                System.out.println(
                        "Please enter valid numbers."
                );
            }
        }
    }

    private void displayResult() {

        if (game.getStatus() == GameStatus.WON) {

            System.out.println(
                    "Winner: " + game.getWinner().getName()
                            + " (" + game.getWinner().getSymbol() + ")"
            );

        } else if (game.getStatus() == GameStatus.DRAW) {

            System.out.println("The game ended in a draw.");
        }
    }
}