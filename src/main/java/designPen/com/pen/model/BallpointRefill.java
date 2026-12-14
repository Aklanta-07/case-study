package designPen.com.pen.model;

public class BallpointRefill implements InkSupply{

    private final Ink ink;

    BallpointRefill(Ink ink) {
        this.ink = ink;
    }

    @Override
    public boolean hasInk() {
       return ink.hasInk();
    }

    @Override
    public double getRemainingInk() {
        return ink.getRemainingInk();
    }

    @Override
    public void consume(double amount) {
        ink.consume(amount);
    }
}
