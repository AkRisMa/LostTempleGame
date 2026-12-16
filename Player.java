public class Player {
    private String name;
    private int health;
    private final int maxHealth = 100;
    private int score;
    // Composition: Player owns and instantiates its own Inventory
    private Inventory inventory;
    // Association: Player is currently located in a Room
    private Room currentRoom;

    public Player(String name) {
        this.name = (name == null || name.trim().isEmpty()) ? "Explorer" : name.trim();
        this.health = maxHealth;
        this.score = 0;
        this.inventory = new Inventory();
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getScore() {
        return score;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }

    // Encapsulated state modification with validation
    public void takeDamage(int amount) {
        if (amount > 0) {
            this.health -= amount;
            if (this.health < 0) {
                this.health = 0;
            }
            System.out.println("[!] You took " + amount + " damage! Current HP: " + this.health + "/" + maxHealth);
        }
    }

    public void heal(int amount) {
        if (amount > 0) {
            this.health += amount;
            if (this.health > maxHealth) {
                this.health = maxHealth;
            }
            System.out.println("[+] You recovered " + amount + " HP! Current HP: " + this.health + "/" + maxHealth);
        }
    }

    public void addScore(int points) {
        if (points > 0) {
            this.score += points;
        }
    }

    public boolean isAlive() {
        return this.health > 0;
    }

    public void displayStatus() {
        System.out.println("\n============= EXPLORER STATUS =============");
        System.out.println("Name     : " + name);
        System.out.println("Health   : " + health + " / " + maxHealth + " HP");
        System.out.println("Score    : " + score + " pts");
        System.out.println("Location : " + (currentRoom != null ? currentRoom.getName() : "Unknown"));
        System.out.println("Items    : " + inventory.getItems().size() + " item(s) carried");
        System.out.println("===========================================");
    }
}