package structural.adapter;

public class PayPalSDK {
    public void doPayment(String currency, double amount) {
        System.out.println("Pay " + currency + " " + amount);
    }
}
