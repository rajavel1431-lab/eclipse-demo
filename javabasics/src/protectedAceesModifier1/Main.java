package protectedAceesModifier1;

public class Main{
	public static void main(String[] args) {
		
		Vechicle v = new Vechicle();
		Vechicle.Bike b = v.new Bike();
		
		b.setSpeed(100);
		System.out.println(b.getSpeed());
		
	}
}
