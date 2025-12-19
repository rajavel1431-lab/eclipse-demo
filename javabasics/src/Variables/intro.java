package Variables;

public class intro {
         
	int instanceVar = 10;
	
	static String staticVar = ("I am Static");
	
	public void showVar() {

		int localvar = 20;
		
		System.out.println("instant="+instanceVar);
		System.out.println("staticvar="+staticVar);
		System.out.println("localvar="+localvar);
	}
	
	public static void main(String[] args) {
		 
		intro obj = new intro();
		obj.showVar();
		
		System.out.println("Accesing static variable using className= "+intro.staticVar);
	}
}
