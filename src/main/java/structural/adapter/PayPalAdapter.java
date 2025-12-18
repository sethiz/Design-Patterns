package structural.adapter;

public class PayPalAdapter implements PaymentProcessor {
    private PayPalSDK payPalSDK;

    public PayPalAdapter(PayPalSDK payPalSDK) {
        this.payPalSDK = payPalSDK;
    }

    @Override
    public void pay(String currency, double amount) {
        payPalSDK.doPayment(currency, amount);
    }
}
