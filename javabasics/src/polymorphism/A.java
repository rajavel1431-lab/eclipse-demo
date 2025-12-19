package polymorphism;

//Variables shadowing

class A {
    static int m = 50;
    int n = 30;
}

class B1 extends A {
    static int m = 40;
    int n = 20;

}
