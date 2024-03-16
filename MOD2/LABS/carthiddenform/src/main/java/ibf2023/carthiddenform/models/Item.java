package ibf2023.carthiddenform.models;

public class Item {
    public String item;
    public int quantity;

    public String getItem() {
        return item;
    }
    public void setItem(String item) {
        this.item = item;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Item [item=" + item + ", quantity=" + quantity + "]";
    }


    public static Item toItem(String str){
        String[] fields = str.split("-");
        Item item = new Item();
        item.setItem(fields[0]);
        item.setQuantity(Integer.parseInt(fields[1]));
        return item;
    }
    
    public String saveToUrl(String added){
        return ("%s-%d").formatted(item, quantity);
    }

    
}
