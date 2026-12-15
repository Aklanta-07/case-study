package designPen.com.pen.model;

import designPen.com.pen.component.PenType;

public interface InkSupply {

    boolean hasInk();

    double getRemainingInk();

    void consume(double amount);

    PenType getPenType();
}
