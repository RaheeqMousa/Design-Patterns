
public class Main {
    public static void main(String[] args) {

        Customer customer = new Customer(
                "Raheeq",
                "raheeq@gmail.com");

        // Create items
        Item laptop = new Item(1200, "Laptop", 7);

        Item mouse = new Item(25, "Wireless Mouse", 8);
        Item iphone = new Item(2500, "iphone 15", 8);

        StorageManager storage= StorageManager.getInstance();
        storage.addItem(laptop);
        storage.addItem(iphone);
        storage.addItem(mouse);

        // Create orders
        Order order1 = new Order(customer);
        OrderItem item1 = new OrderItem(storage.findItem("laptop"),2);
        OrderItem item2 = new OrderItem(storage.findItem("Wireless Mouse"),3);
        OrderItem item4 = new OrderItem(storage.findItem("Wireless Mouse"),2);

        order1.addItem(item1);
        order1.addItem(item2);
        order1.addItem(item4);

        Order order2 = new Order(customer);
        OrderItem item3 = new OrderItem(iphone,3);

        // Add orders to customer
        order2.addItem(item3);

        customer.addOrder(order1);
        customer.addOrder(order2);

        // Display customer information
        System.out.println(customer);

        // Display customer orders
        System.out.println("Customer Orders:");

        for (Order order : customer.getOrders()) {
            System.out.println("-------------------");
            System.out.println(order);
            System.out.println("Total Price: " + order.getTotalPrice());
        }



    }
}