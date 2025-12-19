package castings;

public class Y1 {
      public static void main(String[] args) {
		
    	  Y ref1 = new Z();
    	  
    	  System.out.println(ref1.y);
    	  ref1.display();
    	  
    	  //downcasting
    	  Z ref = (Z) ref1;
    	  
    	  System.out.println(ref.x);
    	  System.out.println(ref1.y);
    	  
    	  ref.displays();
    	  ref1.display();
    	  
	}
      
}
