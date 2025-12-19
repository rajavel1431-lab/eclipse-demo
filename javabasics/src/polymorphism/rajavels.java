package polymorphism;

class rajavel {

    public void playchess() {
        System.out.println("I love to play chess");
    }

    public void food() {
        System.out.println("I love non-veg food");
    }

    static class Sanjay extends rajavel {

        @Override
        public void food() {
            System.out.println("I love veg food");
        }
    }

    public static void main(String[] args) {

        Sanjay obj1 = new Sanjay();  // ✅ correct class name
        obj1.food();

        rajavel obj2 = new rajavel();
        obj2.playchess();
        obj2.food();
    }
}
