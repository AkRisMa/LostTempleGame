import java.util.ArrayList;
import java.util.List;

public class GameMap {
    // Composition: GameMap creates and manages all rooms in the temple
    private List<Room> rooms;
    private Room startingRoom;

    public GameMap() {
        this.rooms = new ArrayList<>();
        initializeMap();
    }

    private void initializeMap() {
        // 1. Create the 5 required rooms
        Room entrance = new Room(
            "Ancient Entrance",
            "Massive moss-covered stone pillars frame the entrance of the Lost Temple.\n" +
            "Faint torchlight flickers against damp walls carved with forgotten warnings.",
            false,
            null
        );

        Room library = new Room(
            "Forgotten Library",
            "Towering shelves filled with crumbling scrolls and dust-choked tomes.\n" +
            "A celestial astrolabe rests in the center of the hall.",
            false,
            null
        );

        Room darkCave = new Room(
            "Dark Cave",
            "A pitch-black subterranean cavern beneath the temple floor.\n" +
            "Water drips steadily from jagged stalactites into an underground pool.",
            false,
            null
        );

        Room sacredChamber = new Room(
            "Sacred Chamber",
            "A solemn sanctuary lined with golden braziers and ancient guardian statues.\n" +
            "A heavy obsidian gate seals the eastern vault.",
            true,
            "Ancient Key"
        );

        Room treasureRoom = new Room(
            "Treasure Room",
            "The legendary inner sanctum! Sunbeams pierce through a high ceiling shaft,\n" +
            "illuminating a jade pedestal holding the Golden Artifact.",
            true,
            null
        );

        // 2. Create Items
        Item torch = new Item("Torch", "A sturdy wooden torch soaked in pitch. Lights up dark areas.", true, 0);
        Item oldMap = new Item("Old Map", "A faded parchment showing cipher notes: 'First primes: 2, 3, 5, 7'.", false, 0);
        Item healingHerb = new Item("Healing Herb", "A luminescent cave herb with restorative properties.", true, 35);
        Item ancientKey = new Item("Ancient Key", "An ornate bronze key engraved with sun symbols.", false, 0);
        Item magicStone = new Item("Magic Stone", "A pulsing sapphire crystal radiating ancient energy.", true, 0);
        Item goldenArtifact = new Item("Golden Artifact", "The legendary Sun Crown of the Lost Temple!", false, 0);

        // Place initial items in rooms
        entrance.addItem(torch);
        library.addItem(oldMap);
        darkCave.addItem(healingHerb);
        treasureRoom.addItem(goldenArtifact);

        // 3. Create 5 distinct Puzzles using PuzzleFactory
        Puzzle entranceRiddle = PuzzleFactory.createPuzzle(
            "RIDDLE",
            "The Guardian's Whisper",
            "I speak without a mouth and hear without ears. I have no body, but I come alive with wind. What am I?",
            "echo",
            "Easy",
            30,
            10
        );
        entrance.setPuzzle(entranceRiddle);

        Puzzle libraryMath = PuzzleFactory.createPuzzle(
            "MATH",
            "Astrolabe Sequence",
            "Complete the sacred sequence carved on the brass rings: 3, 6, 12, 24, [ ? ]",
            "48",
            "Medium",
            40,
            15
        );
        libraryMath.setRewardItem(ancientKey);
        library.setPuzzle(libraryMath);

        Puzzle caveLogic = PuzzleFactory.createPuzzle(
            "LOGIC",
            "Trial of the Three Statues",
            "Statue A says: 'The Magic Stone is inside B.'\n" +
            "Statue B says: 'I am empty.'\n" +
            "Statue C says: 'I hold the Magic Stone.'\n" +
            "Only ONE statue tells the truth. Which statue holds the Magic Stone? (A, B, or C)",
            "B",
            "Medium",
            50,
            15
        );
        caveLogic.setRewardItem(magicStone);
        darkCave.setPuzzle(caveLogic);

        Puzzle chamberItemPuzzle = PuzzleFactory.createPuzzle(
            "ITEM",
            "Altar of Resonance",
            "A hollow recess on the central altar pulses with blue light. It requires a crystal of pure energy.",
            "Magic Stone",
            "Hard",
            60,
            20
        );
        chamberItemPuzzle.setUnlockTargetRoom(treasureRoom);
        sacredChamber.setPuzzle(chamberItemPuzzle);

        Puzzle treasureCode = PuzzleFactory.createPuzzle(
            "CODE",
            "Vault Seal Cipher",
            "Enter the 4-digit code formed by the first four prime numbers mentioned in the Old Map:",
            "2357",
            "Hard",
            80,
            20
        );
        treasureRoom.setPuzzle(treasureCode);

        // 4. Connect Rooms (Graph topology)
        entrance.addExit("north", library);
        entrance.addExit("down", darkCave);
        entrance.addExit("east", sacredChamber);

        library.addExit("south", entrance);
        darkCave.addExit("up", entrance);

        sacredChamber.addExit("west", entrance);
        sacredChamber.addExit("east", treasureRoom);

        treasureRoom.addExit("west", sacredChamber);

        // Register all rooms
        rooms.add(entrance);
        rooms.add(library);
        rooms.add(darkCave);
        rooms.add(sacredChamber);
        rooms.add(treasureRoom);

        this.startingRoom = entrance;
    }

    public Room getStartingRoom() {
        return startingRoom;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public Room getRoomByName(String name) {
        for (Room room : rooms) {
            if (room.getName().equalsIgnoreCase(name)) {
                return room;
            }
        }
        return null;
    }
}