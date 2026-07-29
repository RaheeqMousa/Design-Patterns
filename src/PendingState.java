public class PendingState implements OrderState{


    @Override
    public void pay(Order order) {
        System.out.println("Payment sucessful");
        order.setStatus(new PaidState());
    }

    @Override
    public String getStatus() {
        return "Pending";
    }
}
