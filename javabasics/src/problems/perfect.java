package problems;
import java.util.Scanner;
public class perfect {
	static Scanner sc = new Scanner(System.in);
       public static void main(String[] args) {
		
    	   System.out.println("Enter your number");
    	   int n = sc.nextInt();
    	   int sum = 0;
    	   
    	   for(int i = 0; i<n;i++) {
    		   if(n%1==0) {
    			   sum+=1;
    		   }
    		   
    	   }
    	   if(sum == 1) {
			   System.out.println("Its an perfect");
		   }else {
			   System.out.println("its an not perfect");
		   }
	}
}
