package oops;

class Superclass {
   int age;

   Superclass(int age) {
      this.age = age; 		 
   }

   public void getAge() {
      System.out.println("The value of the variable named age in super class is: " +age);
   }
}

public class Inheritence extends Superclass {
   Inheritence(int age) {
      super(age);
   }

   public static void main(String args[]) {
      Inheritence s = new Inheritence(24);
      s.getAge();
   }
}