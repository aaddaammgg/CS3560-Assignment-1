import java.util.ArrayList;
import java.util.Random;

public class SimulationDriver {
    public static void main(String[] args) {
        Random random = new Random();

        runSingleChoiceSimulation(random);

        System.out.println();
        System.out.println("==============================");

        runMultipleChoiceSimulation(random);
    }

    private static void runSingleChoiceSimulation(Random random) {
        ArrayList<String> choices = new ArrayList<>();

        choices.add("A. Java");
        choices.add("B. Python");
        choices.add("C. C++");
        choices.add("D. JavaScript");

        Question question = new Question(
                "Which programming language do you prefer?",
                choices,
                false
        );

        VotingService votingService = new VotingService();
        votingService.configureQuestion(question);

        int studentCount = random.nextInt(11) + 10;

        for (int i = 1; i <= studentCount; i++) {
            Student student = new Student("Student" + i);

            ArrayList<String> answers = new ArrayList<>();

            int randomIndex = random.nextInt(choices.size());

            answers.add(choices.get(randomIndex));

            votingService.submitAnswer(student, answers);
        }

        Student student1 = new Student("Student1");

        ArrayList<String> newAnswer = new ArrayList<>();
        newAnswer.add("A. Java");

        votingService.submitAnswer(student1, newAnswer);

        votingService.printResults();
    }

    private static void runMultipleChoiceSimulation(Random random) {
        ArrayList<String> choices = new ArrayList<>();

        choices.add("A. Java");
        choices.add("B. Python");
        choices.add("C. C++");
        choices.add("D. JavaScript");

        Question question = new Question(
                "Which programming languages have you used?",
                choices,
                true
        );

        VotingService votingService = new VotingService();
        votingService.configureQuestion(question);

        int studentCount = random.nextInt(11) + 10;

        for (int i = 1; i <= studentCount; i++) {
            Student student = new Student("Student" + i);

            ArrayList<String> answers = new ArrayList<>();

            for (String choice : choices) {
                if (random.nextBoolean()) {
                    answers.add(choice);
                }
            }

            if (answers.isEmpty()) {
                int randomIndex = random.nextInt(choices.size());
                answers.add(choices.get(randomIndex));
            }

            votingService.submitAnswer(student, answers);
        }

        Student student1 = new Student("Student1");

        ArrayList<String> newAnswers = new ArrayList<>();
        newAnswers.add("A. Java");
        newAnswers.add("C. C++");

        votingService.submitAnswer(student1, newAnswers);

        votingService.printResults();
    }
}