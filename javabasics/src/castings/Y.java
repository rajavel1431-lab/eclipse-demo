package castings;

class Y {
    int y  =10;
    
    public void display() {
    	System.out.println("I am parent method");
    }
}
 
class Z extends Y{
	int  x = 20;
	
	public void displays() {
		System.out.println("i am child method");
	}
}
