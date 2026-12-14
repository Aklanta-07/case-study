package designPen.com.pen.mechanism.writing;

import designPen.com.pen.model.InkSupply;

public interface WritingMechanism {

    void write(InkSupply inkSupply, String text);
}
