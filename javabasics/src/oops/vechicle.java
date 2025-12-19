package oops;

public class vechicle {
        String brand;
        
        vechicle(String brand){
        	this.brand = brand;
        }
        
        public void start() {
        	System.out.println("car start");
        }
        
        public void stop() {
        	System.out.println("car stop");
        }
        
        class bike extends vechicle{
        	String name;
        	bike(String brand,String name){
        		super(brand);
        		this.name = name;
        	}
        	
        }
        public void run() {
        	System.out.println("car is running");
        }
        
        
        
}
