import java.util.ArrayList;

public class Customer {
    private int id;
    private String name;
    private String email;
    private static int counter=0;
    private ArrayList<Order> orders;

    public Customer() {
        this.orders=new ArrayList<>();
    }

    public Customer(String name, String email) {
        this.id = ++counter;
        this.name = name;
        this.email = email;
        this.orders=new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order){
        orders.add(order);
    }

    public void removeOrder(Order order){
        orders.remove(order);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", orders=" + orders +
                '}';
    }
}
