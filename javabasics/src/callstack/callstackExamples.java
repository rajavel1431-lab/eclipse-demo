package callstack;

public class callstackExamples {
	
	  public static void D() {
   	   System.out.println("I am D");
      }
	
	  public static  void C() {
   	   System.out.println("I am c");
      }
	       
	  public static void B() {
		  C();
   	   System.out.println("I am B");
      }
	
	       public  static void A() {
	    	    B();
	    	   System.out.println("I am A");
	       }
           public static void main(String[] args) {
			
        	   A();
        	   D();
        	   
        	   
		}  
}
