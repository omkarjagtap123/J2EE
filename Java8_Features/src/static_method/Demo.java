 package static_method;

public interface Demo {

	int a = 20;
	
	public default void test()
	{
		System.out.println("demo() test");
	}
	
	public static void m1()
	{
		System.out.println("m1() of Demo");
	}
}
