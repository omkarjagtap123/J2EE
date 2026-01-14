package anonymousClass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;



public class User 
{
	public static void main(String[] args) {
		
	
	Student s1 = new Student(12,"Allen",348);
	Student s2 = new Student(5,"Collin",234);
	Student s3 = new Student(32,"Ram",487);
	
	ArrayList<Student> al = new ArrayList<Student>();
	al.add(s1);
	al.add(s2);
	al.add(s3);
	
	System.out.println("\nBefore sorting: ");
	System.out.println(al);
	
	Comparator<Student> sortbyid = new Comparator<Student>() {

		@Override
		public int compare(Student s1, Student s2) {
			
			return s1.getId()-s2.getId();
		}
		
	};
	
	Collections.sort(al, sortbyid);
	System.out.println("\nAfter sorting by id : ");
	System.out.println(al);
	
	Comparator<Student> sortbyName = new Comparator<Student>() {

		@Override
		public int compare(Student s1, Student s2) {
			
			return s1.getName().compareTo(s2.getName());
		}
		
	};
	
	Collections.sort(al, sortbyName);
	System.out.println("\nAfter sorting by id : ");
	System.out.println(al);
	
	Comparator<Student> sortbySalary = new Comparator<Student>() {

		@Override
		public int compare(Student s1, Student s2) {
			
			return (int) (s1.getSalary()-s2.getSalary());
		}
		
	};
	
	Collections.sort(al, sortbySalary);
	System.out.println("\nAfter sorting by salary : ");
	System.out.println(al);
	
}
}

