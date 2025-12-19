package LambdaExpression;


interface Vechicle{
	void start();
}

class Car{
	public static void main(String[] args) {
		
		Vechicle obj = ()->{
			System.out.println("start");
		};
		
		obj.start();
}
}


