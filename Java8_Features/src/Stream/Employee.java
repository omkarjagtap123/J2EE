package Stream;

public class Employee {
	//wajp to print details of only those employees whose salary is more than 2000
	//create an arraylist object 
	
	private int empid;
	private String name;
	private double salary;
	private String dept;
	
	public Employee(int empid, String name, double salary, String dept) {
		super();
		this.empid = empid;
		this.name = name;
		this.salary = salary;
		this.dept = dept;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public Employee(int empid, String name, double salary) {
		super();
		this.empid = empid;
		this.name = name;
		this.salary = salary;
	}
	public String toString()
	{
		return " empid: "+empid+" name: "+name+  " salary :"+salary+ " dept:"+dept;
	}
}
