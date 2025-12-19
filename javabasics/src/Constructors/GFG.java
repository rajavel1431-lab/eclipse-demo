package Constructors;
class GFG {
    public static void main(String[] args)
    {
        // This would invoke the parameterized constructor
        System.out.println("First Object");
        
        copyConstructor geek1 = new copyConstructor("Sweta", 68);
        System.out.println("GeekName: " + geek1.name + " and GeekId: " + geek1.id);
                          

        System.out.println();

        // This would invoke the copy constructor
        System.out.println("Copy Constructor used Second Object");
        
        copyConstructor geek2 = new copyConstructor(geek1);         
        System.out.println("GeekName: " + geek2.name + " and GeekId: " + geek2.id);
                          
    }
}
