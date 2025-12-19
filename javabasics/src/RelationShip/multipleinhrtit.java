//package RelationShip;
//
//// First interface
//interface Parent1 {
//    int a = 10; // public, static, and final by default
//    void showA();
//}
//
//// Second interface
//interface Parent2 {
//    int b = 20;
//    void showB();
//}
//
//// Child class implementing multiple interfaces
//class Child implements Parent1, Parent2 {
//    public void showA() {
//        System.out.println("Value of a: " + a);
//    }
//
//    public void showB() {
//        System.out.println("Value of b: " + b);
//    }
//
//    public static void main(String[] args) {
//        Child obj = new Child();
//        obj.showA();
//        obj.showB();
//    }
//}
//
//// Java does not allow multiple inheritance of classes,
////but it allows multiple inheritance through interfaces.
////
////So, one class can implement multiple interfaces safely.
