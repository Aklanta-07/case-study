package designPen.com.pen;

import designPen.com.pen.factory.PenFactory;
import designPen.com.pen.model.*;

public class PenApplication {

    public static void main(String[] args) {

        Pen pen = PenFactory.createCappedBallpointPen();

        pen.open();
        pen.write("1st case study");

        System.out.println(
                "Remaining ink: " + pen.checkInkLevel()
        );

        pen.close();

        try {
            pen.write("This should fail");
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        InkSupply newRefill = new BallpointRefill(new Ink(100));
        pen.replaceRefill(newRefill);
        System.out.println("Refill replaced successfully");

        InkSupply gelRefill =
                new GelRefill(new Ink(100));

        try {
            pen.replaceRefill(gelRefill);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
