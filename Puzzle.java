import java.util.Scanner;

// Abstract class defining the blueprint for all puzzle types
public abstract class Puzzle implements Interactable {
    private String title;
    private String question;
    private String difficulty;
    private int rewardScore;
    private int damagePenalty;
    private boolean solved;
    private Item rewardItem;
    private Room unlockTargetRoom;

    public Puzzle(String title, String question, String difficulty, int rewardScore, int damagePenalty) {
        this.title = title;
        this.question = question;
        this.difficulty = difficulty;
        this.rewardScore = rewardScore;
        this.damagePenalty = damagePenalty;
        this.solved = false;
    }

    public String getTitle() {
        return title;
    }

    public String getQuestion() {
        return question;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public int getRewardScore() {
        return rewardScore;
    }

    public int getDamagePenalty() {
        return damagePenalty;
    }

    public boolean isSolved() {
        return solved;
    }

    public void setRewardItem(Item rewardItem) {
        this.rewardItem = rewardItem;
    }

    public void setUnlockTargetRoom(Room unlockTargetRoom) {
        this.unlockTargetRoom = unlockTargetRoom;
    }

    // Template method utilizing Polymorphism via abstract methods
    @Override
    public void interact(Player player) {
        if (this.solved) {
            System.out.println("\n[*] The mechanism for '" + this.title + "' has already been solved.");
            return;
        }

        System.out.println("\n===========================================");
        System.out.println("PUZZLE CHALLENGE: " + this.title + " [" + this.difficulty + "]");
        System.out.println("===========================================");
        presentChallenge();

        Scanner scanner = GameManager.getInstance().getScanner();
        System.out.print("\nYour Answer (or type 'cancel' to step back): ");
        String input = scanner.nextLine().trim();

        if (input.equalsIgnoreCase("cancel")) {
            System.out.println("You step away from the ancient mechanism.");
            return;
        }

        if (checkAnswer(input, player)) {
            this.solved = true;
            System.out.println("\n[SUCCESS] Correct! The ancient mechanism clicks into place!");
            player.addScore(this.rewardScore);
            System.out.println("[+] Reward: +" + this.rewardScore + " Score!");

            if (this.rewardItem != null) {
                System.out.println("[+] A hidden compartment opens, revealing: " + this.rewardItem.getName());
                this.rewardItem.collect(player);
            }

            if (this.unlockTargetRoom != null && this.unlockTargetRoom.isLocked()) {
                this.unlockTargetRoom.unlock();
                System.out.println("[UNLOCKED] The passage to '" + this.unlockTargetRoom.getName() + "' is now open!");
            }
        } else {
            System.out.println("\n[FAILED] Incorrect! A defensive trap triggers!");
            player.takeDamage(this.damagePenalty);
        }
    }

    // Abstract methods to be implemented differently by each subclass
    protected abstract void presentChallenge();
    protected abstract boolean checkAnswer(String input, Player player);
}