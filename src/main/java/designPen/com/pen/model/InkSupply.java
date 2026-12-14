package designPen.com.pen.model;

public interface InkSupply {

    boolean hasInk();

    double getRemainingInk();

    void consume(double amount);
}
