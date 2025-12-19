package problems;
import java.util.Scanner;

public class xylem {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter your number: ");
        int number = sc.nextInt();
        
        int last = number % 10;    // last digit
        number /= 10;              // remove last digit
        
        int m_sum = 0;
        
        while (number > 9) {       // extract all middle digits
            m_sum += number % 10;
            number /= 10;
        }
        
        int first = number;        // first digit
        
        if (m_sum == (first + last)) {
            System.out.println("Xylem Number");
        } else {
            System.out.println("Phloem Number");
        }
    }
}
