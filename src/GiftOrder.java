import java.util.ArrayList;

public class GiftOrder extends Order{


    public GiftOrder(Customer customer) {
        super(customer);
    }

    @Override
    public double getTotalPrice() {
        final double TAX=5.0;
        System.out.println("A gift tax of 5$ has been added to the total price");
        return super.getTotalPrice()+TAX;
    }

    @Override
    public String getType() {
        return "Gift Type";
    }
}
