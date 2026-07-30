import java.util.ArrayList;

public class NormalOrder extends Order{

    public NormalOrder(Customer customer) {
        super(customer);
    }

    @Override
    public String getType() {
        return "Normal Order Type";
    }
}
