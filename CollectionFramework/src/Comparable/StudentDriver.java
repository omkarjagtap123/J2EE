package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.ListIterator;

public class StudentDriver {

	public static void main(String[] args) {
		
		Student s1 = new Student(12,"Ram",89.43);
		Student s2 = new Student(6,"Allen",50.43);
		Student s3 = new Student(20,"Hari",33.43);
		
		ArrayList<Student> al = new ArrayList<>();
		
		al.add(s1);
		al.add(s2);
		al.add(s3);
		
//		ListIterator itr = al.listIterator();
//		while(itr.hasNext())
//		{
//			System.out.println(itr.next());
//		}
		
		System.out.println(al);
		
		Collections.sort(al);
		
		System.out.println(al);
	}

}
