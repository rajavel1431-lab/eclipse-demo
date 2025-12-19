package ObjectClass;

 class object {
         
	public class person extends object{
		//rem remembers
		
		String name = "pranav";
		int age = 16;
		
		public static void main(String[] args) {
			
			object p1 = new object();
			
			System.out.println(p1);
			System.out.println(p1.toString());
			
		}
	}
}
