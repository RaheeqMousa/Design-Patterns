public class PayPalAdapter implements PaymentProcessor{
    private PayPalAPI paypal;

    public PayPalAdapter(PayPalAPI paypalapi){
        this.paypal=paypalapi;
    }

    @Override
    public void pay(double amount) {
        this.paypal.makePayPalPayment(amount);
    }
}
