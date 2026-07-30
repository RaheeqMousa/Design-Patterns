public interface OrderFactory {

    Order createOrder(Customer cust);
    Payment createPayment();
}
