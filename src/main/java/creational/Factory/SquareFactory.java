package creational.Factory;

public class SquareFactory implements ShapeFactory {
    private final int side;

    public SquareFactory(int side) {
        this.side = side;
    }

    @Override
    public Shape create() {
        return new Square(side);
    }
}