package static_method;

public class User {
	public static void main(String[] a) {
		
		Demo d = new D();
		d.test();
	//	d.m1(); //CTE //This static method of interface Demo can only be accessed as Demo.m1
		
		Demo.m1();//static method interface
		
		System.out.println(d.a); //static variable of interface
		
	}
}
