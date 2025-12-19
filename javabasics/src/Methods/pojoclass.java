package Methods;
import java.io.Serializable;
class pojoclass implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name;
    private int age;
    private String Pattern;
    
    public pojoclass() {
    	//load instruction
    	name = "raja";
    	age = 21;
    	Pattern = "star";
    }
    
    //getters
    public String getName() {
    	return name;
    }
    public int getage() {
    	return age;
    }
    public String getPattern() {
    	return Pattern;
    }
    
    //setters
    public void setName(String name) {
    	this.name = name;
    }
    public void setage(int age) {
    	this.age = age;
    }
    public void setPattern(String Pattern) {
    	this.Pattern = Pattern;
    }
    
    public void display() {
    	System.out.println("Enter your name:"+name);
    	System.out.println("enter your age:"+age);
    	System.out.println("enter your pattern:"+Pattern);
    }
}
