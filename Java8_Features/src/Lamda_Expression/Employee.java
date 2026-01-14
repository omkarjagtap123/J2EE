package Lamda_Expression;

import java.util.Comparator;

//import interfacePractice.Student;

public class Employee 
{
	
	private int id;
	private String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	Employee(int id,String name)
	{
		this.id=id;
		this.name=name; 
	}
	
	public int compare(Object o1, Object o2) {
		Employee s1 = (Employee)o1;
		Employee s2 = (Employee)o2;
		return s1.getName().compareTo(s2.getName());
	}


}
