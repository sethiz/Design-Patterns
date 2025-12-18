package structural.adapter;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new RupayProcessor();
        paymentProcessor.pay("Rupee", 200.0);
        paymentProcessor = new PayPalAdapter(new PayPalSDK());
        paymentProcessor.pay("USD", 100.0);
    }
}
