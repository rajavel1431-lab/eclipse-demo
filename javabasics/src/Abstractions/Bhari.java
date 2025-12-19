package Abstractions;

// Abstract class
abstract class Bhari {
    // Abstract methods
    public abstract void Briyani();
    public abstract void CurdRice();
    public abstract void Fishcurry();
}

// Subclass that implements the abstract methods
class Chef extends Bhari {

    public void Briyani() {
        System.out.println("Briyani is ready!");
    }

    public void CurdRice() {
        System.out.println("Curd Rice is ready!");
    }

    public void Fishcurry() {
        System.out.println("Fish Curry is ready!");
    }
}


