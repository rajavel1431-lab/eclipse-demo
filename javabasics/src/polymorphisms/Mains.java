package polymorphisms;

public class Mains {

    public static void main(String[] args) {

        Parent parent = new Parent();
        Child child = new Child();

        Parent polymorphicObj = new Child();

        parent.func();          // Parent.func()
        parent.func(10);        // Parent.func(int)
        child.func(20);         // Child.func(int)
        polymorphicObj.func(30); // Child.func(int)
    }
}
