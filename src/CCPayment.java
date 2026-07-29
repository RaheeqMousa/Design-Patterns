public class CCPayment implements PaymentStrategy {

    private String CCNumber;

    @Override
    public void pay(double amount) {
        System.out.println("The Payment is using Credit Card with an amount of "+amount);
    }
}
