package Interfaaces;
//Main class to test
public class TestABC {
 public static void main(String[] args) {
     C obj = new C();
     obj.display();  // From class A
     obj.print();    // From interface B
 }
}
