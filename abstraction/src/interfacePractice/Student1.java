package interfacePractice;

public class Student1 {
	
	private int id;
	private String name;
	private String branch;
	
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

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	Student1()
	{
		
	}
	
	public Student1(int id, String name, String branch) {
		super();
		this.id = id;
		this.name = name;
		this.branch = branch;
	}
	
	public String toString()
	{
		return "ID:"+id+" name: "+name+" branch:"+branch;
	}


}
