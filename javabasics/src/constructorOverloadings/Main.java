package constructorOverloadings;

public class Main {
       
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		
		Const  c = new Const("Raja");
		
		Const c1 = new Const("Raja",21);
		
		Const c2 = new Const(10000000L);
	}
}
