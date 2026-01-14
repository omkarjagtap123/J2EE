package default_type_method;

public class Driver 
{
	public static void main(String[] args) {
		
		A obj1 = new B();
		obj1.test();//test() B
		obj1.m1(); //m1() of A interface
		
		A obj2 = new C();
		obj2.test();
		obj2.m1();
		
		
	}
}
