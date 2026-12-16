import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Room {
    private String name;
    private String description;
    private boolean locked;
    private String requiredItemName;
    // Aggregation: Room holds items and an optional puzzle
    private List<Item> items;
    private Puzzle puzzle;
    private Map<String, Room> exits;

    public Room(String name, String description, boolean locked, String requiredItemName) {
        this.name = name;
        this.description = description;
        this.locked = locked;
        this.requiredItemName = requiredItemName;
        this.items = new ArrayList<>();
        this.exits = new LinkedHashMap<>();
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isLocked() {
        return locked;
    }

    public void unlock() {
        this.locked = false;
    }

    public String getRequiredItemName() {
        return requiredItemName;
    }

    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public List<Item> getItems() {
        return items;
    }

    public void setPuzzle(Puzzle puzzle) {
        this.puzzle = puzzle;
    }

    public Puzzle getPuzzle() {
        return puzzle;
    }

    public void addExit(String direction, Room room) {
        exits.put(direction.toLowerCase(), room);
    }

    public Map<String, Room> getExits() {
        return exits;
    }

    public void displayRoomDetails() {
        System.out.println("\n=======================================================");
        System.out.println("LOCATION: " + name.toUpperCase());
        System.out.println("=======================================================");
        System.out.println(description);

        System.out.println("\n[Visible Items]");
        if (items.isEmpty()) {
            System.out.println(" - None");
        } else {
            for (Item item : items) {
                System.out.println(" - " + item.getName());
            }
        }

        System.out.println("\n[Chamber Mechanism / Puzzle]");
        if (puzzle == null) {
            System.out.println(" - None");
        } else {
            String status = puzzle.isSolved() ? "[SOLVED]" : "[ACTIVE - " + puzzle.getDifficulty() + "]";
            System.out.println(" - " + puzzle.getTitle() + " " + status);
        }

        System.out.println("\n[Exits]");
        for (Map.Entry<String, Room> entry : exits.entrySet()) {
            Room target = entry.getValue();
            String lockTag = target.isLocked() ? " (LOCKED)" : " (OPEN)";
            System.out.println(" - " + entry.getKey().toUpperCase() + " -> " + target.getName() + lockTag);
        }
        System.out.println("=======================================================");
    }
}