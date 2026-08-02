public class NormalFactory extends OrderFactory{

    @Override
    public Order createOrder(Customer cust){
        return new NormalOrder(cust);
    }
}
