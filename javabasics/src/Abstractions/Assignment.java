package Abstractions;

// Abstract class
abstract class Assignment {
    String trainer;
    String topic;

    // Constructor
    Assignment(String trainer, String topic) {
        this.trainer = trainer;
        this.topic = topic;
    }

    // Abstract method
    public abstract void submit();
}

// Java assignment class
class JavaAssignment extends Assignment {

    JavaAssignment(String trainer, String topic) {
        super(trainer, topic);
    }

    @Override
    public void submit() {
        System.out.println("Submit Java assignment on " + topic + " by " + trainer);
    }
}

// SQL assignment class
class SQLAssignment extends Assignment {

    SQLAssignment(String trainer, String topic) {
        super(trainer, topic);
    }

    @Override
    public void submit() {
        System.out.println("Submit SQL assignment on " + topic + " by " + trainer);
    }
}

// Web Technology assignment class
class WebtechAssignment extends Assignment {

    WebtechAssignment(String trainer, String topic) {
        super(trainer, topic);
    }

    @Override
    public void submit() {
        System.out.println("Submit Web Technology assignment on " + topic + " by " + trainer);
    }
}


