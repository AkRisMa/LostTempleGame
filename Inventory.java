import java.util.ArrayList;
import java.util.List;

public class Inventory {
    // Aggregation: Inventory holds references to Item objects
    private List<Item> items;

    public Inventory() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    public boolean hasItem(String itemName) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(itemName.trim())) {
                return true;
            }
        }
        return false;
    }

    public Item getItemByName(String itemName) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(itemName.trim())) {
                return item;
            }
        }
        return null;
    }

    public List<Item> getItems() {
        return items;
    }

    public void displayInventory() {
        System.out.println("\n================ INVENTORY ================");
        if (items.isEmpty()) {
            System.out.println("Your backpack is currently empty.");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.println((i + 1) + ". " + items.get(i).getName());
            }
        }
        System.out.println("===========================================");
    }
}