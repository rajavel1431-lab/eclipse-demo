package operators;

public class multiple {
        public static void main(String[] args) throws InterruptedException {
        	
        	double wallet = 12000;
        	
        	System.out.println("initial amount"+wallet);
        	
        	double price = 12000;
        	double qty = 3;
        	
        	double bill = price * qty;
        	
        	System.out.println(price);
        	System.out.println(qty);
        	
        	System.out.println("*******processing");
        	Thread.sleep(3000);
        	
        	System.out.println("total bill"+bill);
			
		}
}
