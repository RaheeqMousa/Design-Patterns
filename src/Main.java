
public class Main {
    public static void main(String[] args) {

        Customer customer = new Customer(
                "Raheeq",
                "raheeq@gmail.com");

        // Create items
        Item laptop = new Item(1200, "Laptop", 7);

        Item mouse = new Item(25, "Wireless Mouse", 8);
        Item iphone = new Item(2500, "iphone 15", 8);

        // Create orders
        OrderItem item1 = new OrderItem(laptop,2);
        OrderItem item2 = new OrderItem(mouse,3);
        OrderItem item4 = new OrderItem(mouse,3);

        OrderFactory factory= new GiftFactory();
        Order order=factory.createOrder(customer);

        order.addItem(item1);
        order.addItem(item2);
        order.addItem(item4);

        Payment payment= factory.createPayment();
        payment.pay(order.getTotalPrice());



    }
}