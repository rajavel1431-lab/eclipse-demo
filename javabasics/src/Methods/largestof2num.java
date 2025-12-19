package Methods;
import java.util.Scanner;
public class largestof2num {
      static Scanner sc = new Scanner(System.in);
      public static void main(String[] args) {
		System.out.println("Enter your numbers");
		int a = sc.nextInt();
		System.out.println("Enter your second number");
		int b = sc.nextInt();
		
		int res = largestof2(a,b);
		System.out.println("largest of two number:"+res);
	}
      public static int largestof2(int a,int b) {
    	  if(a>b) {
    		  return a;
    	  }else {
    		  return b;
    	  }
      }
      
}
