package Array;
import java.util.Arrays;
import java.util.Scanner;
public class userinput {
      static Scanner sc = new Scanner(System.in);
      public static void main(String[] args) {
    	  
    	  System.out.print("Enter your number");
    	  int size = sc.nextInt();
    	  
    	  int [] a = new int[size];
    	  System.out.println("before trversing"+Arrays.toString(a));
    	  
    	  for(int i =0;i<a.length;i++) {
    		  System.out.println("array of element all  a["+i+"]:");
       		  a[i] = sc.nextInt();
    		  
    	  }
    		  System.out.println(Arrays.toString(a));
    
    	  
		
	}
       
       
}
