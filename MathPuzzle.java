public class MathPuzzle extends Puzzle {
    private int correctNumber;

    public MathPuzzle(String title, String question, int correctNumber, String difficulty, int rewardScore, int damagePenalty) {
        super(title, question, difficulty, rewardScore, damagePenalty);
        this.correctNumber = correctNumber;
    }

    @Override
    protected void presentChallenge() {
        System.out.println("Rotating stone dials display a numerical sequence:");
        System.out.println(getQuestion());
        System.out.println("(Hint: Enter the missing integer value)");
    }

    @Override
    protected boolean checkAnswer(String input, Player player) {
        try {
            int parsed = Integer.parseInt(input.trim());
            return parsed == this.correctNumber;
        } catch (NumberFormatException e) {
            System.out.println("[!] Invalid input: You must enter a valid integer number.");
            return false;
        }
    }
}