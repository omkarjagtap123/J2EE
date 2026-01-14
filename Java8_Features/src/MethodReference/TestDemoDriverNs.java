package MethodReference;

public class TestDemoDriverNs {

	public static void main(String[] args) {
		//non static method syntax for method reference
		
		TestDemons obj= new TestDemons();
		Demo obj1 = obj :: print;
		obj1.m1();
		
		System.out.println();

	}

}
