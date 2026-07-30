public class GiftFactory implements OrderFactory{

    @Override
    public Order createOrder(Customer cust) {
        return new GiftOrder(cust);
    }

    @Override
    public Payment createPayment() {
        return new CCPayment();
    }

}
