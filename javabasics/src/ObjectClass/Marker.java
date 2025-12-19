package ObjectClass;

public class Marker {
           
    String color;
    int price;
    
    // Constructor name must match class name (Marker)
    public Marker(String color, int price) {
        super();
        this.color = color;
        this.price = price;
    }
    
    // states of the object
    public String toString() {
        return color + ":" + price;
    }
    
    public static void main(String[] args) {
        
        Marker m1 = new Marker("Red", 100);
        System.out.println(m1);
        
        Marker m2 = new Marker("Blue", 70);
        System.out.println(m2);
    }
}
