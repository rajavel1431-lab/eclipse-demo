package RelationShip;

class car {
     private String name;
     private double price;
     private String color;
      private Engine e;
      
      public car(String name,double price,String color,Engine e) {
    	  this.name = name;
    	  this.price = price;
    	  this.color = color;
    	  this.e = e;
      }
      
      //getterd
      public String getname() {
    	  return name;
      }
      public double getprice() {
    	  return price;
      }
      public String getcolor() {
    	  return color;
      }
      public void getEngine() {
    	  return;
      }
      
      //setters
      
      public void setname(String name) {
    	  this.name = name;
      }
      public void setprice(double price) {
    	  this.price = price;
      }
      public void setcolor(String color) {
    	  this.color = color;
      }
      public void setEngine(Engine e) {
    	  this.e = e;
      }
      
      //behaviours
      public void detailsofcar() {
    	  System.out.println("name:"+name);
    	  System.out.println("price:"+price);
    	  System.out.println("color"+color);
    	  e.detailsofEngine();
      }
}
