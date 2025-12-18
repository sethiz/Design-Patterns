package creational;

import creational.AbstractFactory.FlatShapeFactory;
import creational.AbstractFactory.RoundShapeFactory;
import creational.AbstractFactory.Shape2D;
import creational.AbstractFactory.Shape3D;
import creational.Builder.User;
import creational.Factory.CircleFactory;
import creational.Factory.Shape;
import creational.Factory.ShapeFactory;
import creational.Factory.SquareFactory;
import creational.Singleton.Singleton;

public class Main {
    public static void main(String[] args) {
        // singleton
        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();
        System.out.println(obj1.hashCode());
        System.out.println(obj2.hashCode());
        System.out.println();

        // builder
        User user = User.builder()
                .name("Shubham")
                .active(true)
                .id(1)
                .build();
        System.out.println("name - " + user.getName());
        System.out.println();

        // factory
        ShapeFactory factory = new CircleFactory(5);
        Shape shape = factory.create();
        shape.print();
        System.out.println(shape.area());
        factory = new SquareFactory(4);
        shape = factory.create();
        shape.print();
        System.out.println(shape.area());
        System.out.println();

        // abstract factory
        creational.AbstractFactory.ShapeFactory factory1 = new FlatShapeFactory(4);
        Shape2D shape2D = factory1.create2D();
        Shape3D shape3D = factory1.create3D();
        System.out.println("2d area - " + shape2D.area());
        System.out.println("3d volume - " + shape3D.volume());
        factory1 = new RoundShapeFactory(3);
        shape2D = factory1.create2D();
        shape3D = factory1.create3D();
        System.out.println("2d area - " + shape2D.area());
        System.out.println("3d volume - " + shape3D.volume());
    }
}