package creational.Factory;

public class CircleFactory implements ShapeFactory {
    private final int radius;

    public CircleFactory(int radius) {
        this.radius = radius;
    }

    @Override
    public Shape create() {
        return new Circle(radius);
    }
}
