package Lamda_Expression;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SortUsingEntityName {

	////WAJP to create list of an entity and sort the arraylist with respect to entity name
	public static void main(String[] args) {
		
		Employee e1 = new Employee(110, "Omkar");
		Employee e2 = new Employee(12, "Allen");
		
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(e1);
		al.add(e2);
		System.out.println(al);
		
		Comparator<Employee> c = (s1,s2) -> { return s1.getId()-s2.getId(); };
		Collections.sort(al,c);
		System.out.println(al);
	}

}
