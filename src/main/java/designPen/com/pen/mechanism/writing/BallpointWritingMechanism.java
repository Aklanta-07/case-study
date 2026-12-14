package designPen.com.pen.mechanism.writing;

import designPen.com.pen.model.InkSupply;

public class BallpointWritingMechanism implements WritingMechanism{

    @Override
    public void write(InkSupply inkSupply, String text) {

        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(
                    "Text cannot be empty"
            );
        }

        if (!inkSupply.hasInk()) {
            throw new IllegalStateException(
                    "Ballpoint pen has no ink"
            );
        }

        inkSupply.consume(text.length() * 0.01);
        System.out.println("Ballpoint writing: " + text);
    }
}
