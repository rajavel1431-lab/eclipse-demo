package operators;
import java.util.Scanner;
public class decimal {
	static Scanner sc = new Scanner(System.in);
      public static void main(String[] args) {
		System.out.println("Enter any integer");
		Integer myInteger = sc.nextInt();
		
		System.out.println("Enter any decimal");
	    double Decimal = sc.nextDouble();
	    
	    System.out.println("Enter any character");
	    char c = sc.next().charAt(0);
	    
	    System.out.println("integer:"+myInteger);
	    System.out.println("decimal:"+Decimal);
	    System.out.println("chara:"+c);
	}
}
