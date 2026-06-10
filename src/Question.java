import java.util.ArrayList;

public class Question {
    private final String questionText;
    private final ArrayList<String> candidateAnswers;
    private final boolean multipleChoice;

    public Question(
            String questionText,
            ArrayList<String> candidateAnswers,
            boolean multipleChoice
    ) {
        this.questionText = questionText;
        this.candidateAnswers = candidateAnswers;
        this.multipleChoice = multipleChoice;
    }

    public String getQuestionText() {
        return questionText;
    }

    public ArrayList<String> getCandidateAnswers() {
        return candidateAnswers;
    }

    public boolean isMultipleChoice() {
        return multipleChoice;
    }
}