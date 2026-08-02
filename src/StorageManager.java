import java.util.ArrayList;

/*
This class implements the Singleton design pattern
singleton defines an Instance operation that lets clients
access its unique instance.Instance is a class operation,
and it may be responsible for creating its own unique instance
*/

public class StorageManager {
    private static StorageManager instance;
    private ArrayList<Item> items;

    private StorageManager(){
        items=new ArrayList<>();
    }

    public static synchronized StorageManager getInstance(){
        if(instance==null){
            instance=new StorageManager();
        }
        return instance;
    }

    public void addItem(Item item){
        items.add(item);
    }

    public Item findItem(int id){
        for(int i=0;i<items.size();i++){
            Item currentItem=items.get(i);
            if(items.get(i).getId()==id)
                return currentItem;
        }
        return null;
    }

    public Item findItem(String name){
        for(int i=0;i<items.size();i++){
            Item currentItem=items.get(i);
            if(items.get(i).getTitle().equalsIgnoreCase(name))
                return currentItem;
        }
        return null;
    }

    public boolean incrementItemQuantity(int id,int q){
        for(int i=0;i<items.size();i++){
            Item currentItem=items.get(i);
            if(items.get(i).getId()==id) {
                currentItem.setQuantity(currentItem.getQuantity() + q);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "StorageManager{" +
                "items=" + items +
                '}';
    }
}
