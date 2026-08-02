public class PaidState implements OrderState{
    @Override
    public void pay(Order order) {
        System.out.println("Payment already paid");
    }

    @Override
    public String getStatus() {
        return "Paid";
    }
}
