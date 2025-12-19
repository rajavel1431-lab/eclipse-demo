package Abstraction;

 abstract class Tv {
      
	abstract void turnon();
	abstract void turnoff();
	
	
 }
	class TvRemote extends Tv{
		@Override
		void turnon() {
			System.out.println("tv on");
		}
		
		@Override
		void turnoff() {
			System.out.println("tv off");
		}
	}

