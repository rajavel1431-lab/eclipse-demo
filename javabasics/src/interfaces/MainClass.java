package interfaces;

import interfaces.Vechicle.Bicycle;
import interfaces.Vechicle.Bike;

public class MainClass {
      
	public static void main(String[] args) {
		
		Bicycle bicycle = new Bicycle();
		bicycle.changeGear(1);
		bicycle.speedUp(2);
		bicycle.applyBrakes(1);
		bicycle.printStates();
		
		Bike bike = new Bike();
		bike.changeGear(1);
		bike.speedUp(3);
		bike.applyBrakes(1);
		bike.printStates();
	}
}    
