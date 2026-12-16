public class Item implements Collectible, Interactable {
    private String name;
    private String description;
    private boolean usable;
    private int healAmount;

    public Item(String name, String description, boolean usable, int healAmount) {
        this.name = name;
        this.description = description;
        this.usable = usable;
        this.healAmount = healAmount;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isUsable() {
        return usable;
    }

    public int getHealAmount() {
        return healAmount;
    }

    @Override
    public void collect(Player player) {
        player.getInventory().addItem(this);
        player.addScore(15);
        System.out.println("[+] You picked up: " + this.name + " (+15 Score)");
    }

    @Override
    public void interact(Player player) {
        System.out.println("\n--- ITEM INSPECTION ---");
        System.out.println("Name        : " + this.name);
        System.out.println("Description : " + this.description);
        if (this.usable && this.healAmount > 0) {
            System.out.println("Effect      : Restores " + this.healAmount + " HP when used.");
        } else if (this.usable) {
            System.out.println("Effect      : Can be used to unlock ancient mechanisms.");
        } else {
            System.out.println("Effect      : Quest / Key relic.");
        }
    }
}