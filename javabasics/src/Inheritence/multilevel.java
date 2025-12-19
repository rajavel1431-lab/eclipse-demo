package Inheritence;

class multilevel {
    static int a = 10;

    public static void Grandparent() {
        System.out.println("I am GrandParent method");
    }
}

// Parent class extending multilevel
class parent extends multilevel {
    static int b = 20;

    public static void parents() {
        System.out.println("I am Parent method");
    }
}

// Child class extending parent
class child extends parent {
    static int c = 30;

    public static void main(String[] args) {
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        Grandparent();
        parents();
    }
}
