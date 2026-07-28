public class Item {
    private double price;
    private int id;
    private String title;
    private int quantity;
    private static int counter=0;

    public Item() {
    }

    public Item(double price, String title, int q) {
        this.price = price;
        this.id = ++counter;
        this.title = title;
        this.quantity=q;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int q){
        this.quantity=q;
    }

    public boolean reduceStock(int amount){
        if(amount<=this.quantity){
            this.quantity=this.quantity-amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Item{" +
                "price=" + price +
                ", id=" + id +
                ", title='" + title + '\'' +
                ",stock= "+quantity+'\''+
                '}';
    }
}
