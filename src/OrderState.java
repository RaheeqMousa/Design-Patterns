public interface OrderState {

    void pay(Order order);
    String getStatus();
}
