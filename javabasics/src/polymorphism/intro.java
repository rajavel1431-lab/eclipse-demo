package polymorphism;

class Calculator {

    // Method 1: Add two integers
    int add(int a, int b) {
        return a + b;
    }

    // Method 2: Add three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3: Add two double values
    double add(double a, double b) {
        return a + b;
    }
}

public class intro {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(5, 10));         // calls method 1
        System.out.println(c.add(5, 10, 15));     // calls method 2
        System.out.println(c.add(5.5, 2.5));      // calls method 3
    }
}
