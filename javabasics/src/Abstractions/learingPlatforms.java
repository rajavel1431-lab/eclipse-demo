package Abstractions;

// Abstract class
abstract class LearningPlatforms {
    
    // Abstract methods
    public abstract void begin();
    public abstract void startCourse();
    
    // Concrete method
    public void takeAttendance() {
        System.out.println("Attendance taken");
    }
}

// Subclass that implements abstract methods
class OnlineLearning extends LearningPlatforms {

    @Override
    public void begin() {
        System.out.println("Course has begun");
    }

    @Override
    public void startCourse() {
        System.out.println("Starting the course modules");
    }
}

