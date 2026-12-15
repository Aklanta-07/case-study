package designPen.com.pen.model;

public class Barrel {

    private final String material;
    private final String color;

    public Barrel(String material, String color) {
        this.material = material;
        this.color = color;
    }

    public String getMaterial() {
        return material;
    }

    public String getColor() {
        return color;
    }
}
