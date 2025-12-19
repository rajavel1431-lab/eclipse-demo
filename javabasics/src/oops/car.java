package oops;

 class car {
     String brand;
     String model;
     double price;
     String color;
     static String owner = "rajavel";
     
     public void start() {
    	 System.out.println("car is starting");
    	 
     }
     public void stop() {
    	 System.out.println("car  is stopping");
     }
     
     public void cardetails() {
    	 System.out.println("car name:"+brand);
    	 System.out.println("car model:"+model);
    	 System.out.println("car color:"+color);
    	 System.out.println("car owner:"+owner);
    	 
     }
     
     
}
