package Methods;

public class productFactory {
      public static void main(String[] args) {
		
    	  Product p1 = Product.getProduct("since", 20000);
    	  System.out.println(p1.getName());
    	  System.out.println(p1.getPrice());
    	  
    	  Product p2 = Product.getProduct("shirt", 1000);
    	  System.out.println(p2.getName());
    	  System.out.println(p2.getPrice());
	}
}
