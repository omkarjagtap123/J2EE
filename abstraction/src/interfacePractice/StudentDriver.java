package interfacePractice;

import java.util.ArrayList;
import java.util.Collections;

public class StudentDriver {

	public static void main(String[] args) {
		
		//ctr+shift+O to import
		
		Student s1 = new Student(12,"Allen","CSE");
		Student s2 = new Student(5,"Collin","ELE");
		Student s3 = new Student(32,"Ram","CS");
		
		ArrayList<Student> al = new ArrayList<Student>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		
		System.out.println("Before sorting: ");
		System.out.println(al);
		
		
		System.out.println("\nAfter sorting: ");
		System.out.println("\nsorting by using comparable: ");
		 Collections.sort(al); //using comparable
		 System.out.println(al);
		
		 System.out.println("\nUsing comparator");
		System.out.println("\nsorted by id :");
		Collections.sort(al, new SortById());
		System.out.println(al);
		System.out.println("\nSorted by Name");
		
		Collections.sort(al, new SortByName());
		
		System.out.println(al);
		
		System.out.println("\n Sorted by Branch");
		Collections.sort(al,new SortByBranch());
		System.out.println(al);
		
		
		
	}

}
