import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exitApp = false;

        while (!exitApp) {
            displayMainMenu();
            System.out.print("Select menu option (1-4): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    GameManager.getInstance().startNewGame(scanner);
                    break;
                case "2":
                    displayHowToPlay();
                    break;
                case "3":
                    displayGameInfo();
                    break;
                case "4":
                    System.out.println("\nThank you for playing THE LOST TEMPLE. Goodbye!");
                    exitApp = true;
                    break;
                default:
                    System.out.println("\n[!] Invalid option. Please enter 1, 2, 3, or 4.");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n=======================================================");
        System.out.println("       THE LOST TEMPLE: A PUZZLE ADVENTURE GAME        ");
        System.out.println("=======================================================");
        System.out.println("1. Start New Game");
        System.out.println("2. How to Play");
        System.out.println("3. View Game Information");
        System.out.println("4. Exit Game");
        System.out.println("=======================================================");
    }

    private static void displayHowToPlay() {
        System.out.println("\n--- HOW TO PLAY ---");
        System.out.println("1. Explore 5 interconnected chambers inside the ancient temple.");
        System.out.println("2. Pick up useful items (Torches, Maps, Keys, Magic Stones).");
        System.out.println("3. Solve 5 distinct types of puzzles (Riddle, Math, Logic, Item, Code).");
        System.out.println("4. Wrong puzzle answers trigger traps that reduce your Health Points (HP).");
        System.out.println("5. Complete all 3 Main Quests and retrieve the Golden Artifact to win!");
    }

    private static void displayGameInfo() {
        System.out.println("\n--- GAME INFORMATION ---");
        System.out.println("Title       : The Lost Temple - A Puzzle Adventure Game");
        System.out.println("Genre       : CLI Text-Based Puzzle Adventure");
        System.out.println("Architecture: Pure Java OOP (Encapsulation, Inheritance,");
        System.out.println("              Abstraction, Polymorphism, Singleton & Factory)");
    }
}