package CustomException;
import java.util.Scanner;

public class E4 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Enter your Age");
        int age = sc.nextInt();

        try {
            checkEligibilityofAge(age);
        } catch (NotEligible | Eligible e) {
            e.printStackTrace();
        }
    }

    public static void checkEligibilityofAge(int age) throws NotEligible, Eligible {
        if (age < 18)
            throw new NotEligible("Not eligible to vote");
        if (age > 18)
            throw new Eligible("eligible to vote");
    }
}

@SuppressWarnings("serial")
// custom exceptions
class NotEligible extends Exception {
    public NotEligible(String msg) {
        super(msg);
    }
}

@SuppressWarnings("serial")
class Eligible extends Exception {
    public Eligible(String msg) {
        super(msg);
    }
}
