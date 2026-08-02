public class GiftFactory extends OrderFactory{

    @Override
    public Order createOrder(Customer cust) {
        return new GiftOrder(cust);
    }
}
