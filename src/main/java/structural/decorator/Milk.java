package structural.decorator;

public class Milk extends CoffeeDecorator {
    public Milk(Coffee coffee) {
        super(coffee);
    }

    @Override
    public int cost() {
        return 10 + coffee.cost();
    }
}
