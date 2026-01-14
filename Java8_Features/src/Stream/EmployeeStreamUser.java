package Stream;

import java.util.ArrayList;

public class EmployeeStreamUser {
	public static void main(String[] args) {
		
	
	ArrayList<Employee> al = new ArrayList<>();
	al.add(new Employee(1,"A",2000,"dev"));
	al.add(new Employee(2,"B",3000,"tester"));
	al.add(new Employee(3,"C",4000,"dev"));
	al.add(new Employee(4,"D",5000,"tester"));
	
	EmployeeStream.of(al).filter(e->e.getSalary()>2000).forEach(System.out::println);
	
	System.out.println();
	EmployeeStream.of(al).filter(e->e.getDept().equalsIgnoreCase("dev")).forEach(System.out::println);
	
	//wajp to convert all the employee name in the arraylist to uppercase
	//	EmployeeStream.of(al).map(e->e.setName(e.getName().toUpperCase());
	//	return e;}).forEach(System.out::println);
	
	//create stream of string and perform operations.
	
	
	}
}
