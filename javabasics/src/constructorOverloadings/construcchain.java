package constructorOverloadings;

public class construcchain {
         
	construcchain(){
		this(5);
		System.out.println("this is default");
	}
	
	construcchain(int x){
		this(5, 15);
		
		System.out.println(x);
	}
	
	construcchain(int x,int y){
		
		System.out.println(x*y);
	}
	
	public static void main(String[] args) {
		new construcchain();
	}
}
