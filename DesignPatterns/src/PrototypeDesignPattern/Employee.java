package PrototypeDesignPattern;

public class Employee {

	int id;
	String name;
	String sal;
	String desg;
	
	
	
	public Employee(int id, String name, String sal, String desg) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
		this.desg = desg;
	}

	public static void copy()
	{
		
		
		
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", sal=" + sal + ", desg=" + desg + "]";
	}

	
	
	
}
