package designtictactoe.com.tictactoe.model;

public class Board {

    private final int size;
    private final Symbol[][] grid;

    public Board(int size) {

        if (size <= 0) {
            throw new IllegalArgumentException(
                    "Board size must be positive"
            );
        }

        this.size = size;
        this.grid = new Symbol[size][size];
    }

    public int getSize() {
        return size;
    }

    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < size
                && col >= 0 && col < size;
    }

    public boolean isCellEmpty(int row, int col) {

        if (!isValidPosition(row, col)) {
            return false;
        }

        return grid[row][col] == null;
    }

    public boolean placeSymbol(
            int row, int col, Symbol symbol) {

        if (symbol == null) {
            throw new IllegalArgumentException(
                    "Symbol cannot be null"
            );
        }

        if (!isValidPosition(row, col)) {
            return false;
        }

        if (!isCellEmpty(row, col)) {
            return false;
        }

        grid[row][col] = symbol;

        return true;
    }

    public Symbol getCell(int row, int col) {

        if (!isValidPosition(row, col)) {
            throw new IndexOutOfBoundsException(
                    "Invalid board position"
            );
        }

        return grid[row][col];
    }

    public boolean isFull() {

        for (int row = 0; row < size; row++) {

            for (int col = 0; col < size; col++) {

                if (grid[row][col] == null) {
                    return false;
                }
            }
        }

        return true;
    }

    public void reset() {

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                grid[row][col] = null;
            }
        }
    }

    public void display() {

        for (int row = 0; row < size; row++) {

            for (int col = 0; col < size; col++) {

                Symbol symbol = grid[row][col];

                System.out.print(
                        symbol == null ? "_" : symbol
                );

                if (col < size - 1) {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (row < size - 1) {
                System.out.println(
                        "---------"
                );
            }
        }
    }
}
