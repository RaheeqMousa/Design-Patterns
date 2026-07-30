import java.util.ArrayList;

public class Order {
    private ArrayList<OrderItem> items;
    private Customer customer;
    private int id;
    private static int counter=0;
    private OrderStatus status;
    private String shippingNotes;
    private String shippingAddress;
    private String copunCode;
    private String giftMessage;

    private Order(OrderBuilder builder) {
        this.customer = builder.customer;
        items=new ArrayList<>(builder.items);
        this.id=++counter;
        this.status=builder.status;
        this.shippingAddress= builder.shippingAddress;
        this.shippingNotes=builder.shippingNotes;
        this.copunCode=builder.copunCode;
        this.giftMessage=builder.giftMessage;
    }

    public double getTotalPrice() {
        double price=0;
        for(int i=0;i<items.size();i++){
            price=price+items.get(i).getTotalPrice();
        }
        return price;
    }

    public ArrayList<OrderItem> getItems() {
        return this.items;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public OrderStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                ", customer=" + customer +
                ", id=" + id +
                ", status=" + status +
                ", shippingNotes='" + shippingNotes + '\'' +
                ", shippingAddress='" + shippingAddress + '\'' +
                (copunCode != null ? ", copunCode='" + copunCode + '\'' : "" )+
                (giftMessage!=null? ", giftMessage='" + giftMessage + '\'':"") +
                '}';
    }

    /*
       Separate the construction of a complex object from its representation so that the
       same construction process can create different representations.
    */

    public static class OrderBuilder{
        private ArrayList<OrderItem> items=new ArrayList<>();
        private Customer customer;
        private OrderStatus status= OrderStatus.pending;
        private String shippingAddress;
        private String shippingNotes;
        private String giftMessage;
        private String copunCode;

        public OrderBuilder(Customer customer){
            this.customer=customer;
        }

        public OrderBuilder addItem(OrderItem orderItem){
            OrderItem existing=null;
            for (OrderItem item : this.items) {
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

                    this.items.add(orderItem);

                }else{

                    System.out.println(
                            "Not enough stock for the product "
                                    + orderItem.getItem().getTitle()
                    );

                }
            }

            return this;
        }

        public OrderBuilder setShippingAddress(String str){
            this.shippingAddress=str;
            return this;
        }

        public OrderBuilder setShippingNotes(String str){
            this.shippingNotes=str;
            return this;
        }

        public OrderBuilder removeItem(OrderItem item){
            items.remove(item);
            return this;
        }

        public OrderBuilder setStatus(OrderStatus status) {
            this.status = status;
            return this;
        }

        public OrderBuilder setCopunCode(String str){
            this.copunCode=str;
            return this;
        }

        public OrderBuilder setGiftMsg(String str){
            this.giftMessage=str;
            return this;
        }

        public Order build(){
            return new Order(this);
        }
    }
}
