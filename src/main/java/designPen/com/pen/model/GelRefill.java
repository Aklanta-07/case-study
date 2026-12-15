package designPen.com.pen.model;

import designPen.com.pen.component.PenType;

public class GelRefill implements InkSupply{

    private final Ink ink;

    public GelRefill(Ink ink) {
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
        return PenType.GEL;
    }
}
