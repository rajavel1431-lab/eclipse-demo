package polymorphisms;

public class Parent {

    // Overloaded method
    public void func() {
        System.out.println("Parent.func()");
    }

    // Overloaded method
    public void func(int a) {
        System.out.println("Parent.func(int): " + a);
    }
}
