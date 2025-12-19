package Constructors;

class copyConstructor {
    
    // data members of the class
    String name;
    int id;

    // Parameterized Constructor
    copyConstructor(String name, int id)
    {
        this.name = name;
        this.id = id;
    }

    // Copy Constructor
    copyConstructor(copyConstructor obj2)
    {
        this.name = obj2.name;
        this.id = obj2.id;
    }
}

