package StaticNon;

 class classLoading {
   static boolean a = true;
   {
	   System.out.println("I am multiline nonstatic Initializerss");
   }
   public void play() {
	   System.out.println("I am playing");
   }
   public static void main(String[] args) {
	   System.out.println("hi iam main methods");
	   System.out.println(a);
	   System.out.println(d);
	   System.out.println("Bye from main methods");
}
   static double d = 1.1;
   {
	   System.out.println("I am static mutllines");
   }
}
