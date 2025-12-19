package Exception;

public class E6 {
     
	public static void main(String[] args) {
		
		System.out.println("Planned Start");
		//Husband
		
		try {
			throw new ArrayIndexOutOfBoundsException();
			
		}catch(ArithmeticException e) {
			e.printStackTrace();
			System.out.println("Mars");
			
		}catch(NullPointerException e) {
			e.printStackTrace();
			System.out.println("Venus");
			
		}catch(ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			System.out.println("Earth");
			
		}catch(StringIndexOutOfBoundsException e) {
			e.printStackTrace();
			System.out.println("Mercury");
			
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println("Jupiter");
		}
		
		System.out.println("planned End");
	}
}
