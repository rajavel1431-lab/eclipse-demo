package Inheritence;

 class singlelevel {
    static int y = 20; 
     
     public static void display() {
    	 System.out.println("I am a parent method");
     }
     
     class child extends singlelevel{
    	static int x = 10;
     }
     
       public static void main(String[] args) {
		
    	 System.out.println(y);
    	 //System.out.println(x);
    	 display();
     
       	
}
     
 }
