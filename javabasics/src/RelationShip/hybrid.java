package RelationShip;

class Hybrid {
    static int a = 10;
}

class Childe extends Hybrid {
    static int b = 20;
}

class GrandChild extends Childe {
    static int c = 30;

    public static void main(String[] args) {
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
