package Constructors;
class Geeks {
	//constructor
	Geeks(){
		
		super();//call constructor
		System.out.println("Constructor called");
	}
	//main function
	public static void main(String[] args) {
		
		@SuppressWarnings("unused")
		Geeks g1 = new Geeks();
	}

}
