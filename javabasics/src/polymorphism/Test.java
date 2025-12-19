package polymorphism;

 class Test {
       //Method overloading
	 //Number of Arguments
	 
	 public static void test() {
		 System.out.println("Zero format arguments");
	 }
	 
	 public static void test(int a) {
		 System.out.println("Oneformat arguments");
	 }
	 
	 public static void test(int a, int b) {
		 System.out.println("TWo format arguments");
	 }
	 
	 public static void test(String a, String b) {
		 System.out.println("String format arguments");
	 }
	 
	 public static void test(boolean a,boolean b) {
		 System.out.println("boolean format arguments");
	 }
	 
	 public static void test(char a, char b) {
		 System.out.println("character format arguments");
	 }
	 
	 //Data types of Arguments
	 
	 public static void test1(String c, String d) {
		 System.out.println("String format arguments");
	 }
	 
	 public static void test1(boolean c, boolean d) {
		 System.out.println("String format arguments");
	 }
	 
	 public static void test(int a,double b,boolean c) {
		 System.out.println("boolean character format arguments");
	 }
	 
	 
	 //Order of arguments
	 
	 public static void test(String a, boolean b, char c) {
		 System.out.println("String boolean,character order");
	 }
	 
	 public static void test(char a, boolean b, String c) {
		 System.out.println("character,boolean String order");
	 }
	 
	 public static void test(String a, char b, boolean c) {
		 System.out.println("String character,boolean order");
	 }
	 
	 
	 public static void main(String[] args) {
		
		 //Number of Arguments
		 test();
		 test(10);
		 test(10,20);
		 System.out.println("------------------");
		 
		 //Datatypes of Arguments
		 test1("Hello","Bye");
		 test1(true,false);
		 test('a'+'b');
		 System.out.println("-----------------------");
		 
		 //Order of Arguments
		 test("Hello", true, 'a');
		 test('a',true,"Hello");
		 test("Hello",'a',true);
		 System.out.println("-------------------------");
	}
	 
	 
}
