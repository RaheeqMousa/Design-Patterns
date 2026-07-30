public class CashPayment implements Payment{
    @Override
    public void pay(double money) {
        System.out.println("you paid "+money+" by hand.");
    }
}
