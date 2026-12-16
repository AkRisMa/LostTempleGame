public class ItemPuzzle extends Puzzle {
    private String requiredItemName;

    public ItemPuzzle(String title, String question, String requiredItemName, String difficulty, int rewardScore, int damagePenalty) {
        super(title, question, difficulty, rewardScore, damagePenalty);
        this.requiredItemName = requiredItemName;
    }

    @Override
    protected void presentChallenge() {
        System.out.println("An ancient altar examines what you carry:");
        System.out.println(getQuestion());
        System.out.println("(Hint: Type the exact name of the item from your inventory to place it on the altar)");
    }

    @Override
    protected boolean checkAnswer(String input, Player player) {
        if (!input.equalsIgnoreCase(this.requiredItemName.trim())) {
            System.out.println("[!] That is not the right artifact for this altar.");
            return false;
        }
        if (player.getInventory().hasItem(this.requiredItemName)) {
            System.out.println("[*] You place the " + this.requiredItemName + " onto the glowing pedestal...");
            return true;
        } else {
            System.out.println("[!] You do not possess '" + this.requiredItemName + "' in your inventory!");
            return false;
        }
    }
}