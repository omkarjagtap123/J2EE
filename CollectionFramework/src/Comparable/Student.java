package Comparable;

public class Student implements Comparable{

	private int id;
	private String name;
	private double perc;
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
	public double getPerc() {
		return perc;
	}
	public void setPerc(double perc) {
		this.perc = perc;
	}
	public Student(int id, String name, double perc) {
		super();
		this.id = id;
		this.name = name;
		this.perc = perc;
	}
	
	public String toString()
	{
		return "id: "+id+" Name: "+name+" percentage: "+perc;
	}
	
	@Override
	public int compareTo(Object o) {
		Student s =(Student) o;
		return this.getId()-s.getId();
	}
	
}
