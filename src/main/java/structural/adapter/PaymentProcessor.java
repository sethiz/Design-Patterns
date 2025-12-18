package structural.adapter;

public interface PaymentProcessor {
    void pay(String currency, double amount);
}
