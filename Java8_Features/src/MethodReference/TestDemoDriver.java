package MethodReference;
public class TestDemoDriver {

	public static void main(String[] args) {
		
	//static method syntax for method reference
		Demo obj = TestDemo :: print;
		obj.m1();
		
	}
}
