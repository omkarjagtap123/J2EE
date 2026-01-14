package Hard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class EmployeeDriver {
public static void main(String[] args) {
	
	Employee e1 = new Employee(20, "Allen", 450000);
	Employee e2 = new Employee(12, "Michael", 230000);
	Employee e3 = new Employee(31, "Ram", 120400);
	
	HashMap<Integer, Employee> hm = new HashMap<Integer,Employee>();
	
	hm.put(e1.getId(), e1);
	hm.put(e2.getId(), e3);
	hm.put(e3.getId(), e3);
	
	System.out.println(hm);
	
	ArrayList<Integer> al=  new ArrayList<>(hm.keySet());
	
	
	
		Collections.sort(al);

	for(int  i : al)
	{
		System.out.println(hm.get(i));
	}
	
}
}
