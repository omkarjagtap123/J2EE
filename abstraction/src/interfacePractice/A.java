package interfacePractice;

public interface A {

	// interface we can compile
	//.class file also will get
	//we can have main() method inside interface
	//we cannot use static and no static initializer block
	//we cannot achieve encapsulation using interface
	//we can declare static method as private
	
	//constants variables
	int a = 10; //public static final int a = 10;
	
	//abstract method
	public void test();
	
	//static method
	public static void demo()
	{
		System.out.println("demo");
	}
	
	//static method
	public static void main(String[] args) {
		
		System.out.println("interfaace");	
	}
}
