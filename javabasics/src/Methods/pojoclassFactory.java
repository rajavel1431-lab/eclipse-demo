package Methods;

public class pojoclassFactory {
	public static void main(String[] args) {
		
	
      pojoclass p1 = new pojoclass();
      p1.display();
      
      p1.setName("raja");
      p1.setage(21);
      p1.setPattern("star");
      
      System.out.println("After updating value");
      
      p1.display();
      
     
      
	}
}
