package Abstractions;
// Main class to test
public class learningTest {
    public static void main(String[] args) {
        LearningPlatforms lp = new OnlineLearning();
        lp.begin();
        lp.startCourse();
        lp.takeAttendance();
    }
}
