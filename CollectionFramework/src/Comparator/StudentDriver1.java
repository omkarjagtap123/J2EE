package Comparator;

import java.util.ArrayList;
import java.util.Collections;

import Comparable.Student;

public class StudentDriver1 {

	public static void main(String[] args) {
		
		Student1 s1 = new Student1(12,"Ram",89.43);
		Student1 s2 = new Student1(6,"Allen",50.43);
		Student1 s3 = new Student1(20,"Hari",33.43);
		
		ArrayList<Student1> al = new ArrayList<>();
		
		al.add(s1);
		al.add(s2);
		al.add(s3);
		
		System.out.println("Before sorting");
		System.out.println(al);
		
		System.out.println("After sorting by id");
		Collections.sort(al, new SortById());
		System.out.println(al);
		
		System.out.println("Sorting by Name");
		Collections.sort(al, new SortByName());
		System.out.println(al);
		
		System.out.println("Sorting by Percantage");
		Collections.sort(al, new SortByPerc());
		System.out.println(al);

	}

}
