package Functional_Programming;

public class SupplierDemoUser {
public static void main(String[] args) {
	
	SupplierDemo obj = new SupplierDemo();
	
	System.out.println(obj.m1().get());//Omkar
	
	Supplier s1 = obj.m1();
	System.out.println(obj.m2(s1));//Omkar
}
}
