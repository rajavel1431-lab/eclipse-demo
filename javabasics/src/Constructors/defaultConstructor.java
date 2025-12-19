package Constructors;
class defaultConstructor {
	
	defaultConstructor(){
		
		super();
		System.out.println("Constructor called");
	}
	
	public static void main(String[] args) {
		
		@SuppressWarnings("unused")
		Geeks hello = new Geeks();
	}

}
