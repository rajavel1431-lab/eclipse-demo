package Exception;

public class E7 {
       public static void main(String[] args) {
		
    	   System.out.println("planned Start");
    	   
    	   try {
    		   System.out.println(4/0);
    	   }catch(ArithmeticException e) {
    		   e.printStackTrace();
    		   
    	   }finally {
    		   System.out.println("I am finally block");
    		   System.out.println("I am finally excecuted whether the exception is occur or not");
    	   }
    	   System.out.println("Planned end");
	}
}
