package Exception;

public class E3 {
     
	public static void main(String[] args) {
		
		System.out.println("Planned Start");
		//Husband
		
		try {
			String s = "Hello";
			System.out.println(s.charAt(0));
			System.out.println("Java");
			
		}catch(ArithmeticException e) {
			System.out.println("Mars");
			
		}catch(NullPointerException e) {
			System.out.println("Venus");
			
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Earth");
			
		}catch(StringIndexOutOfBoundsException e) {
			System.out.println("Mercury");
		}
		
		System.out.println("planned End");
	}
}
