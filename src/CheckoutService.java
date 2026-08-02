public class CheckoutService {

    public void checkout(Order order, PaymentProcessor payment) {
        double total = order.getTotalPrice();
        payment.pay(total);
        order.setStatus(OrderStatus.shipped);
    }
}
