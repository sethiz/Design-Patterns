package creational.Factory;

public class Square implements Shape {
    private final int side;
    public Square(int side){
        this.side = side;
    }
    @Override
    public int area() {
        return side * side;
    }
    public void print(){
        System.out.println("I am a square");
    }
}
