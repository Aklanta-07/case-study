package designPen.com.pen.mechanism.opening;

import designPen.com.pen.component.Button;
import designPen.com.pen.component.Spring;

public class RetractableMechanism implements OpeningMechanism{

    private final Spring spring;
    private final Button button;

    private boolean open;

    public RetractableMechanism(Spring spring, Button button) {
        this.spring = spring;
        this.button = button;
    }

    @Override
    public void open() {
        if (open){
            return;
        }

        button.press();
        spring.compress();
        open = true;

        System.out.println("Tip extended");
    }

    @Override
    public void close() {
        if (!open) {
            return;
        }

        button.press();
        spring.release();
        open = false;

        System.out.println("Tip retracted");
    }

    @Override
    public boolean isOpen() {
        return open;
    }
}
