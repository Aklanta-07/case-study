package designPen.com.pen.mechanism.writing;

import designPen.com.pen.model.InkSupply;

public class FountainWritingMechanism implements WritingMechanism{
    @Override
    public void write(InkSupply inkSupply, String text) {

        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(
                    "Text cannot be empty"
            );
        }

        if (!inkSupply.hasInk()) {
            throw new IllegalStateException(
                    "Fountain pen has no ink"
            );
        }

        inkSupply.consume(text.length() * 0.2);
        System.out.println("Fountain pen writing: " + text);
    }
}
