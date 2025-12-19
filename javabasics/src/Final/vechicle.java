package Final;

public class vechicle {
      final static String No = "UPI57849";
      final static String name = "Dominar";
      
      final static String LOCATION;
      static String COUNTRY;
      
      static {
    	  LOCATION = "Mersat";
      }
      {
    	  COUNTRY = "INDIA";
    	  
      }
      
      public static void main(String[] args) {
    	  
    	  //No = 24;  not posible reaasin=gn in final
		
    	  System.out.println(No);
    	  System.out.println(LOCATION);
	}
}
