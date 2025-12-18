package creational.Factory;

public class Circle implements Shape {
    private final int radius;
    public Circle(int radius){
        this.radius = radius;
    }
    public int area() {
        return (int) (Math.PI * radius * radius);
    }
    public void print(){
        System.out.println("I am a circle");
    }
}
