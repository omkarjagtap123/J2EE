package singleTonDesignPattern;
//
//Que.Design a class where only one employee object will be created.

public class Employee {
	
	int eid;
	String name;
	
	private Employee()
	{
		
	}
	
	static Employee obj;
	
	//factory method or helper method
	public static Employee getEmployee()
	{
		if(obj==null)
		{
			obj = new Employee();
		}
		return obj;
	}

}
