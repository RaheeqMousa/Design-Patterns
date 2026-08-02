public class NormalFactory implements OrderFactory{

    @Override
    public Order createOrder(Customer cust){
        return new NormalOrder(cust);
    }

    @Override
    public Payment createPayment() {
        return new CCPayment();
    }

}
