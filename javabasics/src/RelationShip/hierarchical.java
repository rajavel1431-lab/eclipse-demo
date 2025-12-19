package RelationShip;

 class hierarchical {
      static int a = 6;
 }
	
 class child1 extends hierarchical{
	 static int x = 10;
	 public static  void display(){
	  System.out.println("firstchild");
	 System.out.println(a);
	 System.out.println(x);
	 }
 
 }
 
 class child2 extends hierarchical{
	 static int y = 20;
	 public static void display() {
	System.out.println("second child");
	 System.out.println(a);
	 System.out.println(y);
	 }
 }
 
 class child3 extends hierarchical{
	 static int z = 30;
	 public static void display() {
     System.out.println("third child");
	 System.out.println(a);
	 System.out.println(z);
	 }
 }
 

