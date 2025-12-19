package MethodReferences;


//2. Reference to-a non static method
interface Tv{
	void powerbutton();
}
class Remote {
    public void poweron() {
    	System.out.println("TV turned on");
    }
    
    public void poweroff() {
    	System.out.println("TV turned off");
    }
    
    public static void main(String[] args) {
		
    	Remote ref = new Remote();
    	Tv r1 = ref::poweron;
    	
    	r1.powerbutton();
    	
    	Tv r2 = ref::poweroff;
    	r2.powerbutton();
	}
    
    
}
