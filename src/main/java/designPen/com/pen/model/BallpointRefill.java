package designPen.com.pen.model;

import designPen.com.pen.component.PenType;

public class BallpointRefill implements InkSupply{

    private final Ink ink;

    public BallpointRefill(Ink ink) {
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

    @Override
    public PenType getPenType() {
        return PenType.BALLPOINT;
    }
}
