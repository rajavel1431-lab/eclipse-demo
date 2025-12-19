package Exception;

public class E5 {
       public static void main(String[] args) {
		
    	   System.out.println("planned Started");
    	   try {
    		   System.out.println(4/0); 
    	   }catch(ArithmeticException e) {
    		   e.printStackTrace();
    		   System.out.println("Mars");
    	   }
    	   
    	   System.out.println("planned End");
    }
}
