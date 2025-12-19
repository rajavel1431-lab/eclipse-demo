package polymorphisms;


// Parent Class
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

// Child Class 1
class Car extends Vehicle {
    void start() {
        System.out.println("Car starts with a key.");
    }
}

// Child Class 2
class Bike extends Vehicle {
    void start() {
        System.out.println("Bike starts with self-start or kick.");
    }
}

// Child Class 3
class Truck extends Vehicle {
    void start() {
        System.out.println("Truck starts with heavy diesel engine.");
    }
}

public class PolymorphismExample {
    public static void main(String[] args) {

        // Parent reference, child objects
        Vehicle v;

        v = new Car();     // Car object
        v.start();         // Calls Car's start()

        v = new Bike();    // Bike object
        v.start();         // Calls Bike's start()

        v = new Truck();   // Truck object
        v.start();         // Calls Truck's start()
    }
}
