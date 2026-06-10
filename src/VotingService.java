import java.util.ArrayList;

public class VotingService {
    private Question question;
    private ArrayList<Student> students;

    public VotingService() {
        students = new ArrayList<>();
    }

    public void configureQuestion(Question question) {
        this.question = question;
        students.clear();
    }

    public void submitAnswer(
            Student student,
            ArrayList<String> answers
    ) {
        if (question == null) {
            System.out.println("No question has been configured.");
            return;
        }

        if (answers.isEmpty()) {
            System.out.println("At least one answer is required.");
            return;
        }

        if (!question.isMultipleChoice() && answers.size() > 1) {
            System.out.println("Only one answer is allowed.");
            return;
        }

        for (String answer : answers) {
            if (!question.getCandidateAnswers().contains(answer)) {
                System.out.println("Invalid answer.");
                return;
            }
        }

        for (Student savedStudent : students) {
            if (savedStudent.getStudentId().equals(student.getStudentId())) {
                savedStudent.setAnswers(answers);
                return;
            }
        }

        student.setAnswers(answers);
        students.add(student);
    }

    public void printResults() {
        System.out.println();
        System.out.println("Question: " + question.getQuestionText());

        if (question.isMultipleChoice()) {
            System.out.println("Type: Multiple choice");
        } else {
            System.out.println("Type: Single choice");
        }

        System.out.println("Students: " + students.size());
        System.out.println("Results:");

        for (String candidate : question.getCandidateAnswers()) {
            int count = 0;

            for (Student student : students) {
                for (String answer : student.getAnswers()) {
                    if (answer.equals(candidate)) {
                        count++;
                    }
                }
            }

            System.out.println(candidate + ": " + count);
        }
    }
}