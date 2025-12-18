package creational.AbstractFactory;

public class Sphere implements Shape3D {
    private final int radius;

    public Sphere(int radius) {
        this.radius = radius;
    }

    @Override
    public int volume() {
        return (int) ((4.0 / 3.0) * Math.PI * radius * radius * radius);
    }
}
