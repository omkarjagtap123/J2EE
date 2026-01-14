  package anonymousClass;



public class Student 
{

	//Encapsulated class also called in advance java as -> POJO class or Bean class or Entity class 
	
	//comparable anonymous class compiler will automatically create it.
	
	private int id;
	private String name;
//	private String branch;
	private double salary;
	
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

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	Student()
	{
		
	}
	
	public Student(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public String toString()
	{
		return "ID:"+id+" name: "+name+" salary:"+salary;
	}

	//@Override
//	public int compareTo(Object o) {
//		
//		Student s = (Student)o;
//		return this.id - s.id;
//	}
}
