package classandObjects;

public class employee {
        
	private String name;
	private float sal;
	
	//paramaterized constructor
	public employee(String name, float sal) {
		super();
		this.name = name;
		this.sal = sal;
	}
	public String getName() {
		return name;
	}
	public float getSal() {
		return sal;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setSal(float sal) {
		this.sal = sal;
	}
	
	public void displaydetails() {
		System.out.println("name"+name);
		System.out.println("sal"+sal);
	}
	
	
}
