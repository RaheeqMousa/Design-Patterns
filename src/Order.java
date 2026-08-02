import java.util.ArrayList;

public class Order {
    private ArrayList<OrderItem> items;
    private Customer customer;
    private int id;
    private static int counter=0;
    private OrderStatus status;
    private PaymentStrategy paymentStrategy;

    public Order(Customer customer) {
        this.customer = customer;
        items=new ArrayList<>();
        this.id=++counter;
        this.status=OrderStatus.pending;
    }

    public void addItem(OrderItem orderItem){
        OrderItem existing=null;
        for (OrderItem item : items) {
            if(item.getItem().getId() == orderItem.getItem().getId()) {
                existing=item;
                break;
            }
        }

        if(existing != null){

            if(orderItem.getItem().reduceStock(orderItem.getQuantity())){

                existing.setQuantity(
                        existing.getQuantity() + orderItem.getQuantity()
                );

            }else{

                System.out.println(
                        "Not enough stock for the product "
                                + orderItem.getItem().getTitle()
                );

            }

        }else{

            if(orderItem.getItem().reduceStock(orderItem.getQuantity())){

                items.add(orderItem);

            }else{

                System.out.println(
                        "Not enough stock for the product "
                                + orderItem.getItem().getTitle()
                );

            }
        }
    }

    public void removeItem(OrderItem item){
        items.remove(item);
    }

    public ArrayList<OrderItem> getItems() {
        return this.items;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public double getTotalPrice() {
        double price=0;
        for(int i=0;i<items.size();i++){
            price=price+items.get(i).getTotalPrice();
        }
        return price;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public PaymentStrategy getPaymentStrategy(){
        return paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy strategy){
        this.paymentStrategy=strategy;
    }

    public void checkout(){
        double total=getTotalPrice();
        paymentStrategy.pay(total);
    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                "status= "+status+
                ", id=" + id +
                '}';
    }
}
