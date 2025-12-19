package problems;
import java.util.Scanner;
public class prime {
	static Scanner sc = new Scanner(System.in);
       public static void main(String[] args) {
		
    	   System.out.println("Enter your number");
    	   int n = sc.nextInt();
    	   boolean isPrime = true;
    	   
    	   if(n == 1||n ==0) {
    		   isPrime = false;
    	   }else {
    		   for(int i =2;i<n;i++) {
    			   if(n%1==0) {
    				   isPrime = false;
    				   break;
    			   }
    		   }
    	   }
    	   if(isPrime) {
    		   System.out.println("its an prime number");
    	   }else {
    		   System.out.println("its not an prime number");
    	   }
    	 
    	   
	}
}
