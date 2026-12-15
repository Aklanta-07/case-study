package designPen.com.pen.factory;

import designPen.com.pen.component.Button;
import designPen.com.pen.component.Cap;
import designPen.com.pen.component.PenType;
import designPen.com.pen.component.Spring;
import designPen.com.pen.mechanism.opening.CappedMechanism;
import designPen.com.pen.mechanism.opening.OpeningMechanism;
import designPen.com.pen.mechanism.opening.RetractableMechanism;
import designPen.com.pen.mechanism.writing.BallpointWritingMechanism;
import designPen.com.pen.mechanism.writing.WritingMechanism;
import designPen.com.pen.model.*;

public class PenFactory {

    public static Pen createCappedBallpointPen() {
        Barrel barrel = new Barrel("Plastic", "Blue");

        Ink ink = new Ink(100);
        InkSupply inkSupply = new BallpointRefill(ink);

        WritingMechanism writing =
                new BallpointWritingMechanism();

        OpeningMechanism opening =
                new CappedMechanism(new Cap());

        return new Pen(barrel, inkSupply, writing, opening, PenType.BALLPOINT);
    }

    public static Pen createRetractableGelPen() {
        Barrel barrel = new Barrel("Plastic", "Black");

        Ink ink = new Ink(100);
        InkSupply inkSupply = new BallpointRefill(ink);

        WritingMechanism writing =
                new BallpointWritingMechanism();

        OpeningMechanism opening =
                new RetractableMechanism(new Spring(), new Button());

        return new Pen(barrel, inkSupply, writing, opening, PenType.GEL);
    }

    public static Pen createCappedFountainPen() {
        Barrel barrel = new Barrel("Metal", "Black");

        Ink ink = new Ink(100);
        InkSupply inkSupply = new BallpointRefill(ink);

        WritingMechanism writing =
                new BallpointWritingMechanism();

        OpeningMechanism opening =
                new CappedMechanism(new Cap());

        return new Pen(barrel, inkSupply, writing, opening, PenType.FOUNTAIN);
    }
}
