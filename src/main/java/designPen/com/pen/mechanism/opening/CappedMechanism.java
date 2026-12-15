package designPen.com.pen.mechanism.opening;

import designPen.com.pen.component.Cap;

public class CappedMechanism implements OpeningMechanism{

    private final Cap cap;

    public CappedMechanism(Cap cap) {
        this.cap = cap;
    }

    @Override
    public void open() {
        if (isOpen()) {
            return;
        }

        cap.remove();
    }

    @Override
    public void close() {
        if (!isOpen()) {
            return;
        }

        cap.attach();
    }

    @Override
    public boolean isOpen() {
        return !cap.isAttached();
    }
}
