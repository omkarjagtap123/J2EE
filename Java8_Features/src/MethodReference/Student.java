package MethodReference;

public class Student {

	Student()
	{
		System.out.println("Student() ");
	}
	
	public static void main(String[] args) {
		
		Demo obj = Student :: new ;
		obj.m1();
	}
}
