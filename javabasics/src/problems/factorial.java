package problems;
import java.util.Scanner;
public class factorial {
     static Scanner sc = new Scanner(System.in);
     public static void main(String[] args) {
    	 System.out.println("Enter your number");
    	 int n = sc.nextInt();
    	 int fact = 1;
    	 
    	 for(int i =0;i<=n;i++) {
    		 fact = fact * 1;
    	 }
    	 System.out.println("factorial of number"+n+"are is"+fact);
          		
	}
}
