package RelationShip;

public class Engine {
       int cc;
       String type;
       String stroke;
       int rpm;
       
       //constructor
       public Engine(int cc,String type,String stroke,int rpm) {
    	   this.cc = cc;
    	   this.type = type;
    	   this.stroke = stroke;
    	   this.rpm = rpm;
       }
       
       public void detailsofEngine() {
    	   System.out.println("cc:"+cc);
    	   System.out.println("type:"+type);
    	   System.out.println("stroke:"+stroke);
    	   System.out.println("rpm:"+rpm);
       }
       
}
