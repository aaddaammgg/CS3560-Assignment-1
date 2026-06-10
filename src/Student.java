import java.util.ArrayList;

public class Student {
    private final String studentId;
    private ArrayList<String> answers;

    public Student(String studentId) {
        this.studentId = studentId;
        answers = new ArrayList<>();
    }

    public String getStudentId() {
        return studentId;
    }

    public ArrayList<String> getAnswers() {
        return answers;
    }

    public void setAnswers(ArrayList<String> answers) {
        this.answers = answers;
    }
}