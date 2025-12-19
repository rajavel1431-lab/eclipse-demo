package polymorphisms;

public class parents {

	void print() {
		System.out.println("car engine started");
	}
	
	static class childclass extends parents{
		void print() {
			System.out.println("car is accelerated");
		}
	}
	
	static class childclass1 extends parents{
		void print() {
			System.out.println("car is running");
		}
	}
	
	
	
}
