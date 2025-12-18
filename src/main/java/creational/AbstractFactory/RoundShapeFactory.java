package creational.AbstractFactory;

public class RoundShapeFactory implements ShapeFactory{
    private final int radius;
    public RoundShapeFactory(int radius){
        this.radius = radius;
    }
    @Override
    public Shape2D create2D() {
        return new Circle(radius);
    }

    @Override
    public Shape3D create3D() {
        return new Sphere(radius);
    }
}
