package structural.adapter;

public class RupayProcessor implements PaymentProcessor {
    @Override
    public void pay(String currency, double amount) {
        System.out.println("Pay " + currency + " " + amount);
    }
}
