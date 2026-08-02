public class CCPayment implements Payment{

    @Override
    public void pay(double money) {
        System.out.println("You paid "+money+" with a credit card");
    }
}
