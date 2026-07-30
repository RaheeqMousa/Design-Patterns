
public class Main {
    public static void main(String[] args) {

        Customer customer = new Customer(
                "Raheeq",
                "raheeq@gmail.com");

        // Create items
        Item laptop = new Item(1200, "Laptop", 7);

        Item mouse = new Item(25, "Wireless Mouse", 8);
        Item iphone = new Item(2500, "iphone 15", 8);

        OrderItem item1 = new OrderItem(laptop,2);
        OrderItem item2 = new OrderItem(mouse,3);
        OrderItem item4 = new OrderItem(mouse,3);

        // Create orders
        Order order1 = new Order.OrderBuilder(customer)
                .setShippingAddress("Ramallah, Al-Irsal Street")
                .setShippingNotes("Deliver it after 5 PM")
                .setGiftMsg("Happy Birthday!")
                .setCopunCode("ABC5")
                .addItem(item1)
                .addItem(item2)
                .build();

        System.out.println(order1);

    }
}