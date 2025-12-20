package structural.decorator;

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();
        System.out.println("Cost - " + coffee.cost());
        coffee = new Milk(coffee);
        System.out.println("Cost - " + coffee.cost());
        coffee = new Caramel(coffee);
        System.out.println("Cost - " + coffee.cost());
    }
}
