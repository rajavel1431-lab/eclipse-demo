package CustomException;

public class E1 {
      public static void main(String[] args) {
		
    	  System.out.println("Main Start");
    	  
    	  try {
    		  m1();
    	  }catch(Exception e) {
    		  e.printStackTrace();
    	  }
    	  
    	  System.out.println("main end");
	}
     public static void m1() {
    	 System.out.println("M1 start");
    	 m1();//unchecked Exception
    	 System.out.println("M1 End");
     }
     
     public static void m2() {
    	 System.out.println("M1 start");
    	 m3();
    	 System.out.println("M1 End");
     }
     
     public static void m3() {
    	 System.out.println("M1 start");
    	 System.out.println(4/0);
    	 System.out.println("M1 End");
     }
     
    
}
