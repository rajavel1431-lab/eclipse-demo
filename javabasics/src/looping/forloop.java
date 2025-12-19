package looping;
import java.util.Scanner;
public class forloop {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
		
    	System.out.println("Enter your number");
    	int num = sc.nextInt();
    	
    	System.out.print("Enter your table num"+num);
    	
    	for(int i = 0;i<=10;i++) {
    		System.out.println("num"+"x"+i+"="+(num*i));
    	}
	}
}
