package operators;
import java.util.Scanner;
public class condition {
	   static Scanner sc = new Scanner(System.in); 
      public static void main(String[] args) {
    	  
    	  System.out.print("\t\t\t Enter your number");
    	  int num = sc.nextInt();
    	  
    	  System.out.println((num >0)?"It is true":"It is +ve");
    	  
    	  String res = (num%2==0)?"It is even number":"its an odd number";
    	  System.out.println("result is"+res);
		
	}
}
