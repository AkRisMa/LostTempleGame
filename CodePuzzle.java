public class CodePuzzle extends Puzzle {
    private String secretCode;

    public CodePuzzle(String title, String question, String secretCode, String difficulty, int rewardScore, int damagePenalty) {
        super(title, question, difficulty, rewardScore, damagePenalty);
        this.secretCode = secretCode;
    }

    @Override
    protected void presentChallenge() {
        System.out.println("A locked bronze lock requires a 4-digit cipher:");
        System.out.println(getQuestion());
        System.out.println("(Hint: Enter the exact 4-digit numeric code)");
    }

    @Override
    protected boolean checkAnswer(String input, Player player) {
        return input.equals(this.secretCode.trim());
    }
}