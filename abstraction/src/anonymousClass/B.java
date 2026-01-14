package anonymousClass;

public interface B {

	public void run();
	
	public static void test() //static method wont inherited.
	{
		System.out.println("test...");
	}
	
	public default void m1()
	{
		System.out.println("m1..");
	}
}
