// Factory Method Pattern to encapsulate Puzzle creation
public class PuzzleFactory {
    public static Puzzle createPuzzle(String type, String title, String question, String answer,
                                      String difficulty, int rewardScore, int damagePenalty) {
        switch (type.toUpperCase()) {
            case "RIDDLE":
                return new RiddlePuzzle(title, question, answer, difficulty, rewardScore, damagePenalty);
            case "MATH":
                return new MathPuzzle(title, question, Integer.parseInt(answer), difficulty, rewardScore, damagePenalty);
            case "LOGIC":
                return new LogicPuzzle(title, question, answer, difficulty, rewardScore, damagePenalty);
            case "CODE":
                return new CodePuzzle(title, question, answer, difficulty, rewardScore, damagePenalty);
            case "ITEM":
                return new ItemPuzzle(title, question, answer, difficulty, rewardScore, damagePenalty);
            default:
                throw new IllegalArgumentException("Unknown puzzle type: " + type);
        }
    }
}