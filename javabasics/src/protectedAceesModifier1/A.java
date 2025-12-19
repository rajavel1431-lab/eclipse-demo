package protectedAceesModifier1;

class Vechicle{
	protected int speed;
	
	class Bike extends Vechicle{
		void setSpeed(int s) {
			speed = s;
		}
		
		int getSpeed(){
			 return speed;
		}
	}
}
