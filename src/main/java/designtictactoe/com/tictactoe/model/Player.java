package designtictactoe.com.tictactoe.model;

public class Player {

    private final String id;
    private final String name;
    private final Symbol symbol;

    public Player(String id, String name, Symbol symbol) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Player ID is required");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Player name is required");
        }

        if (symbol == null) {
            throw new IllegalArgumentException("Player symbol is required");
        }

        this.id = id;
        this.name = name;
        this.symbol = symbol;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Symbol getSymbol() {
        return symbol;
    }
}
