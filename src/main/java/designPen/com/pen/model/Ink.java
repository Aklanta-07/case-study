package designPen.com.pen.model;

public class Ink {

    private double quantity;

    public Ink(double quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Ink quantity cannot be negative"
            );
        }

        this.quantity = quantity;
    }

    public boolean hasInk() {
        return quantity > 0;
    }

    public double getRemainingInk() {
        return quantity;
    }

    public void consume(double amount) {
        if (quantity <= 0 || amount > quantity) {
            throw new IllegalArgumentException(
                    "Invalid ink consumption"
            );
        }

        quantity -= amount;
    }
}
