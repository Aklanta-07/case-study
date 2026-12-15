package designPen.com.pen.model;

import designPen.com.pen.component.PenType;
import designPen.com.pen.mechanism.opening.OpeningMechanism;
import designPen.com.pen.mechanism.writing.WritingMechanism;

public class Pen {

    private final Barrel barrel;
    private InkSupply inkSupply;
    private final WritingMechanism writingMechanism;
    private final OpeningMechanism openingMechanism;
    private final PenType penType;

    public Pen(Barrel barrel, InkSupply inkSupply, WritingMechanism writingMechanism, OpeningMechanism openingMechanism, PenType penType) {
        this.barrel = barrel;
        this.writingMechanism = writingMechanism;
        this.openingMechanism = openingMechanism;
        this.penType = penType;

        validateRefill(inkSupply);
        this.inkSupply = inkSupply;
    }

    public void open() {
        openingMechanism.open();
    }

    public void close() {
        openingMechanism.close();
    }

    public void write(String text) {
        if (!openingMechanism.isOpen()) {
            throw new IllegalStateException(
                    "Cannot write: Pen is closed"
            );
        }

        writingMechanism.write(inkSupply, text);
    }

    public double checkInkLevel() {
        return inkSupply.getRemainingInk();
    }

    public void replaceRefill(InkSupply newRefill) {
        if (openingMechanism.isOpen()) {
            throw new IllegalStateException(
                    "Close the pen before replacing refill"
            );
        }

        validateRefill(newRefill);
        this.inkSupply = newRefill;
    }

    private void validateRefill(InkSupply refill) {
        if (refill == null) {
            throw new IllegalArgumentException(
                    "Refill cannot be null"
            );
        }

        if (refill.getPenType() != penType) {
            throw new IllegalArgumentException(
                    "Incompatible refill for this pen"
            );
        }
    }
}
