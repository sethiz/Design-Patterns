package creational.AbstractFactory;

public class FlatShapeFactory implements ShapeFactory{
    private final int side;
    public FlatShapeFactory(int side){
        this.side = side;
    }
    @Override
    public Shape2D create2D() {
        return new Square(side);
    }

    @Override
    public Shape3D create3D() {
        return new Cube(side);
    }
}
