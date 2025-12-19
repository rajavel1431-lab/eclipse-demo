package polymorphism;

class car {
	
	//COnstructor overloading
     car(){
    	 System.out.println("No Arguments");
     }
     
     car(String name){
    	 System.out.println("One argumenmts");
     }
     
     car(String name, double price){
    	 System.out.println("Two arguments");
     }
     
     public static void main(String[] args) {
		
    	 car c1 = new car();
    	 car c2 = new car("BMW");
    	 car c3 = new car("AUDI", 12000);
    	 
    	 System.out.println(c1);
    	 System.out.println(c2);
    	 System.out.println(c3);
    			 
	}
}
