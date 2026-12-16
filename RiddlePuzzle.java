public class RiddlePuzzle extends Puzzle {
    private String correctAnswer;

    public RiddlePuzzle(String title, String question, String correctAnswer, String difficulty, int rewardScore, int damagePenalty) {
        super(title, question, difficulty, rewardScore, damagePenalty);
        this.correctAnswer = correctAnswer;
    }

    @Override
    protected void presentChallenge() {
        System.out.println("Ancient inscription etched in stone reads:");
        System.out.println("\"" + getQuestion() + "\"");
        System.out.println("(Hint: Answer with a single English word)");
    }

    @Override
    protected boolean checkAnswer(String input, Player player) {
        return input.equalsIgnoreCase(this.correctAnswer.trim());
    }
}