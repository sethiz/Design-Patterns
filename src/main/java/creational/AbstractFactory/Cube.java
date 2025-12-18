package creational.AbstractFactory;

public class Cube implements Shape3D {
    private final int side;

    public Cube(int side) {
        this.side = side;
    }

    @Override
    public int volume() {
        return side * side * side;
    }
}
