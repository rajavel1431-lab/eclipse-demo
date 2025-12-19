package Array;
import java.util.Scanner;
public class models {
	static Scanner sc  =new Scanner(System.in);
       public static void main(String[] args) {
		
    	   int [][] a = new int[3][3];
    	   System.out.print("Enter your number");
    	   
    	   for(int i =0;i<a.length;i++) {
    		   for(int j = 0;j<a[i].length;j++) {
    			   a[i][j] = sc.nextInt();
    			   
    		   }
    		   System.out.println();
    	   }
    	   System.out.println("------------------");
    	   
    	   for(int i =0;i<a.length;i++) {
    		   for(int j =0;i<a[i].length;j++) {
    			   System.out.println(a[i][j]+" ");
    		   }
    		   System.out.println();
    	   }
	}
}
