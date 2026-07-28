import java.util.ArrayList;

public class OrderItem {
    private Item item;
    private int quantity;
    private static int counter=0;
    private int id;


    public OrderItem() {
    }

    public OrderItem(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
        this.id=++counter;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice(){
        return this.item.getPrice()*quantity;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "item=" + item +
                ", quantity=" + quantity +
                '}';
    }
}
