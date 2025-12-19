package CustomException;
import java.io.FileNotFoundException;
public class E3 {
      
	public static void main(String[] args) {
		
		System.out.println("Planned Start");
		
		try {
			checkAge();
		}catch(FileNotFoundException|InterruptedException| ArithmeticException e) {
			e.printStackTrace();
		}
		System.out.println("Planned end");
	}

	private static void checkAge()throws FileNotFoundException,InterruptedException,ArithmeticException{
		// TODO Auto-generated method stub
		
		int age = 98;
		
		if(age<18)
			throw new FileNotFoundException("young");
		
		else if(age<66)
		    throw new ArithmeticException("too old");
		
		else
			throw new InterruptedException("expire");
		
		
	}
	
}
