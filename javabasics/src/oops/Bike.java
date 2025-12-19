package oops;

 class Bike {
     String name;
     double price;
     String color;
     
         Bike(String name,double price,String color){
    	 this.name = name;
    	 this.price = price;
    	 this.color = color;
     }
    	 
    	 
    	 public  void Bikedetails(){
    		 System.out.println("name of the details "+name);
    		 System.out.println("prices"+price);
    		 System.out.println("color of the detail"+color);
    	 }
    
}
