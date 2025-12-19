package Inheritences;

//Main class
public class mainclass {
public static void main(String[] args) {
   Animal a;
   a = new Dog();
   a.sound();  

   a = new Cat();
   a.sound(); 

   a = new Cow();
   a.sound();  
}
}
