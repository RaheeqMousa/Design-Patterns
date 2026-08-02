public class CashPayment implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("The Payment is using Cash with an amount of "+amount);
    }
}
