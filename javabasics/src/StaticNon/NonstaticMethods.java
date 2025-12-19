package StaticNon;

class NonstaticMethods {

    public void play() {
        System.out.println("I am playing");
    }

    public void study() {
        System.out.println("I am studying");
    }

    public static void main(String[] args) {
        // Create an object of NonstaticMethods
        NonstaticMethods obj = new NonstaticMethods();

        // Call non-static methods using the object
        obj.play();
        obj.study();
    }
}
