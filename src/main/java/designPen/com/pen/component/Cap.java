package designPen.com.pen.component;

public class Cap {

    private boolean attached = true;

    public void remove() {
        attached = false;
        System.out.println("Cap removed");
    }

    public void attach() {
        attached = true;
        System.out.println("Cap attached");
    }

    public boolean isAttached() {
        return attached;
    }
}
