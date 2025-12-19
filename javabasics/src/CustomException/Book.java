package CustomException;
import java.util.Scanner;

public class Book {
    
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        int balance = 5000;
        
        try {
            withdraw(balance);
        } 
        catch (InsufficientBalance e) {
            e.printStackTrace();
            System.out.println("Transaction failed");
        } 
        finally {
            System.out.println("Transaction closed");
        }
    }
    
    public static void withdraw(int balance) {
        System.out.println("Enter how much amount you want");
        int amount = sc.nextInt();
        
        if (amount <= balance) {
            System.out.println("Transaction successful");
        } 
        else {
            throw new InsufficientBalance("Insufficient balance to withdraw " + amount);
        }
    }
}

@SuppressWarnings("serial")
// Custom exception class
class InsufficientBalance extends RuntimeException {
    public InsufficientBalance(String message) {
        super(message);
    }
}
