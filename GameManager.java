import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// Singleton Pattern: Central controller for game state and progression
public class GameManager {
    private static GameManager instance;
    private Player player;
    private GameMap gameMap;
    private List<Quest> quests;
    private Scanner scanner;
    private boolean isRunning;

    private GameManager() {
        // Private constructor prevents direct instantiation
    }

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void startNewGame(Scanner scanner) {
        this.scanner = scanner;
        System.out.print("\nEnter your explorer's name: ");
        String playerName = scanner.nextLine();

        this.player = new Player(playerName);
        this.gameMap = new GameMap();
        this.player.setCurrentRoom(gameMap.getStartingRoom());
        initializeQuests();
        this.isRunning = true;

        System.out.println("\nWelcome, " + player.getName() + "! Your expedition into The Lost Temple begins...");
        player.getCurrentRoom().displayRoomDetails();
        gameLoop();
    }

    private void initializeQuests() {
        this.quests = new ArrayList<>();
        quests.add(new Quest("Quest 1: Key of the Ancients", "Solve the Forgotten Library astrolabe puzzle to obtain the Ancient Key."));
        quests.add(new Quest("Quest 2: Enter the Sanctum", "Use the Ancient Key to unlock and enter the Sacred Chamber."));
        quests.add(new Quest("Quest 3: The Golden Relic", "Breach the Treasure Room and claim the Golden Artifact."));
    }

    private void gameLoop() {
        while (isRunning) {
            if (checkEndConditions()) {
                break;
            }

            System.out.println("\n--- AVAILABLE ACTIONS ---");
            System.out.println("1. Move to Another Room");
            System.out.println("2. Look Around / Inspect Room");
            System.out.println("3. Take Item from Room");
            System.out.println("4. Interact with Room Puzzle");
            System.out.println("5. Open Inventory (Use / Inspect Items)");
            System.out.println("6. View Character Status & Quests");
            System.out.println("7. Quit to Main Menu");
            System.out.print("Choose an action (1-7): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleMove();
                    break;
                case "2":
                    player.getCurrentRoom().displayRoomDetails();
                    break;
                case "3":
                    handleTakeItem();
                    break;
                case "4":
                    handleSolvePuzzle();
                    break;
                case "5":
                    handleInventory();
                    break;
                case "6":
                    player.displayStatus();
                    displayQuests();
                    break;
                case "7":
                    System.out.println("Abandoning expedition... Returning to Main Menu.");
                    isRunning = false;
                    break;
                default:
                    System.out.println("[!] Invalid choice. Please enter a number between 1 and 7.");
            }

            updateQuests();
        }
    }

    private void handleMove() {
        Room current = player.getCurrentRoom();
        Map<String, Room> exits = current.getExits();

        System.out.println("\nWhere would you like to go?");
        for (Map.Entry<String, Room> entry : exits.entrySet()) {
            System.out.println(" - " + entry.getKey().toUpperCase() + " (" + entry.getValue().getName() + ")");
        }
        System.out.print("Enter direction (or 'cancel'): ");
        String dir = scanner.nextLine().trim().toLowerCase();

        if (dir.equals("cancel")) {
            return;
        }

        if (!exits.containsKey(dir)) {
            System.out.println("[!] There is no passage in that direction.");
            return;
        }

        Room targetRoom = exits.get(dir);

        // Check lock condition
        if (targetRoom.isLocked()) {
            String reqItem = targetRoom.getRequiredItemName();
            if (reqItem != null && player.getInventory().hasItem(reqItem)) {
                System.out.println("[*] You use the '" + reqItem + "' to unlock the door to " + targetRoom.getName() + "!");
                targetRoom.unlock();
            } else if (reqItem != null) {
                System.out.println("[LOCKED] The door to " + targetRoom.getName() + " is locked. It requires: " + reqItem);
                return;
            } else {
                System.out.println("[LOCKED] The passage to " + targetRoom.getName() + " is sealed by an ancient mechanism in this chamber.");
                return;
            }
        }

        // Special atmospheric check for Dark Cave
        if (targetRoom.getName().equals("Dark Cave") && !player.getInventory().hasItem("Torch")) {
            System.out.println("\n[WARNING] It is pitch black inside the Dark Cave! Without a Torch, you stumble over sharp rocks!");
            player.takeDamage(10);
            if (!player.isAlive()) {
                return;
            }
        }

        player.setCurrentRoom(targetRoom);
        System.out.println("\nYou travel " + dir.toUpperCase() + " into the " + targetRoom.getName() + ".");
        targetRoom.displayRoomDetails();
    }

    private void handleTakeItem() {
        Room current = player.getCurrentRoom();
        List<Item> roomItems = current.getItems();

        if (roomItems.isEmpty()) {
            System.out.println("\n[!] There are no items left to take in this room.");
            return;
        }

        // Security check: Golden Artifact requires solving the Treasure Room Vault Seal Cipher
        if (current.getName().equals("Treasure Room") && current.getPuzzle() != null && !current.getPuzzle().isSolved()) {
            System.out.println("\n[!] A shimmering energy barrier protects the Golden Artifact! Solve the Vault Seal Cipher first.");
            return;
        }

        System.out.println("\nSelect an item to take:");
        for (int i = 0; i < roomItems.size(); i++) {
            System.out.println((i + 1) + ". " + roomItems.get(i).getName());
        }
        System.out.print("Enter item number (or 0 to cancel): ");

        try {
            int idx = Integer.parseInt(scanner.nextLine().trim());
            if (idx == 0) return;
            if (idx >= 1 && idx <= roomItems.size()) {
                Item selected = roomItems.get(idx - 1);
                selected.collect(player); // Collectible interface call
                current.removeItem(selected);
            } else {
                System.out.println("[!] Invalid item number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("[!] Please enter a valid number.");
        }
    }

    private void handleSolvePuzzle() {
        Room current = player.getCurrentRoom();
        Puzzle puzzle = current.getPuzzle();

        if (puzzle == null) {
            System.out.println("\n[!] There is no puzzle mechanism in this room.");
            return;
        }

        // Polymorphism in action: interact() dispatches to the specific Puzzle subclass
        puzzle.interact(player);
    }

    private void handleInventory() {
        Inventory inv = player.getInventory();
        inv.displayInventory();

        if (inv.getItems().isEmpty()) {
            return;
        }

        System.out.println("Options: [1] Inspect Item  [2] Use Item  [0] Back");
        System.out.print("Choose option: ");
        String opt = scanner.nextLine().trim();

        if (opt.equals("0")) return;

        System.out.print("Enter item number from list: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim());
            if (idx < 1 || idx > inv.getItems().size()) {
                System.out.println("[!] Invalid item selection.");
                return;
            }
            Item item = inv.getItems().get(idx - 1);

            if (opt.equals("1")) {
                item.interact(player); // Interactable interface call
            } else if (opt.equals("2")) {
                if (item.isUsable() && item.getHealAmount() > 0) {
                    player.heal(item.getHealAmount());
                    inv.removeItem(item);
                    System.out.println("[*] Consumed " + item.getName() + ".");
                } else if (item.getName().equals("Torch")) {
                    System.out.println("[*] You hold the burning Torch high, illuminating nearby shadows.");
                } else {
                    System.out.println("[!] This item cannot be used directly here. Try using it on a locked door or puzzle altar.");
                }
            } else {
                System.out.println("[!] Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("[!] Invalid numeric input.");
        }
    }

    private void displayQuests() {
        System.out.println("\n=============== MAIN QUESTS ===============");
        for (Quest q : quests) {
            String status = q.isCompleted() ? "[COMPLETED]" : "[IN PROGRESS]";
            System.out.println(status + " " + q.getTitle());
            System.out.println("   -> " + q.getDescription());
        }
        System.out.println("===========================================");
    }

    private void updateQuests() {
        // Quest 1: Obtain Ancient Key
        if (!quests.get(0).isCompleted() && player.getInventory().hasItem("Ancient Key")) {
            quests.get(0).complete();
            player.addScore(50);
        }

        // Quest 2: Enter Sacred Chamber
        if (!quests.get(1).isCompleted() && player.getCurrentRoom().getName().equals("Sacred Chamber")) {
            quests.get(1).complete();
            player.addScore(50);
        }

        // Quest 3: Retrieve Golden Artifact
        if (!quests.get(2).isCompleted() && player.getInventory().hasItem("Golden Artifact")) {
            quests.get(2).complete();
            player.addScore(100);
        }
    }

    private boolean checkEndConditions() {
        // Defeat condition
        if (!player.isAlive()) {
            System.out.println("\n#######################################################");
            System.out.println("                 GAME OVER - YOU PERISHED              ");
            System.out.println("#######################################################");
            System.out.println("The ancient traps of The Lost Temple claimed another explorer.");
            displaySummary(false);
            isRunning = false;
            return true;
        }

        // Victory condition
        if (player.getInventory().hasItem("Golden Artifact")) {
            updateQuests();
            System.out.println("\n#######################################################");
            System.out.println("             VICTORY - TEMPLE CONQUERED!               ");
            System.out.println("#######################################################");
            System.out.println("Congratulations, " + player.getName() + "! You claimed the legendary Golden Artifact!");
            displaySummary(true);
            isRunning = false;
            return true;
        }

        return false;
    }

    private void displaySummary(boolean isVictory) {
        int solvedCount = 0;
        int totalPuzzles = 0;
        for (Room room : gameMap.getRooms()) {
            if (room.getPuzzle() != null) {
                totalPuzzles++;
                if (room.getPuzzle().isSolved()) {
                    solvedCount++;
                }
            }
        }

        System.out.println("\n================ EXPEDITION SUMMARY ================");
        System.out.println("Outcome        : " + (isVictory ? "VICTORY" : "DEFEAT"));
        System.out.println("Explorer Name  : " + player.getName());
        System.out.println("Final Health   : " + player.getHealth() + " / " + player.getMaxHealth() + " HP");
        System.out.println("Final Score    : " + player.getScore() + " pts");
        System.out.println("Puzzles Solved : " + solvedCount + " / " + totalPuzzles);
        System.out.print("Items Collected: ");
        List<Item> items = player.getInventory().getItems();
        if (items.isEmpty()) {
            System.out.println("None");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.print(items.get(i).getName() + (i < items.size() - 1 ? ", " : "\n"));
            }
        }
        System.out.println("====================================================");
    }
}