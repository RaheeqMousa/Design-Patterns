public class CCPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("The Payment is using Credit Card with an amount of "+amount);
    }
}
