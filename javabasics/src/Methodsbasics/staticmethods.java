package Methodsbasics;

class Test {
    static void hello() {
        System.out.println("Hello");
    }
}
public class staticmethods {
    public static void main(String[] args) {
        Test.hello(); // Call static method directly without creating object
    }
}