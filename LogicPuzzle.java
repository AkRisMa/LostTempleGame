public class LogicPuzzle extends Puzzle {
    private String correctOption;

    public LogicPuzzle(String title, String question, String correctOption, String difficulty, int rewardScore, int damagePenalty) {
        super(title, question, difficulty, rewardScore, damagePenalty);
        this.correctOption = correctOption;
    }

    @Override
    protected void presentChallenge() {
        System.out.println("Three statues stand before you with engraved statements:");
        System.out.println(getQuestion());
        System.out.println("(Hint: Choose the correct option letter, e.g., A, B, or C)");
    }

    @Override
    protected boolean checkAnswer(String input, Player player) {
        return input.equalsIgnoreCase(this.correctOption.trim());
    }
}