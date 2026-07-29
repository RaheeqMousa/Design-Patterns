
//delivery service class implements observer since it is a watcher
// and waiting for a change
public class DeliveryService implements Observer{
    @Override
    public void update(String message) {
        System.out.println(
                "Delivery system received: " + message
        );

        System.out.println(
                "Preparing delivery..."
        );
    }

}
