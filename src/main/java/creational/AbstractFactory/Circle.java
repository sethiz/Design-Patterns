package creational.AbstractFactory;

public class Circle implements Shape2D {
    private final int radius;
    public Circle(int radius){
        this.radius = radius;
    }
    public int area() {
        return (int) (Math.PI * radius * radius);
    }
}
