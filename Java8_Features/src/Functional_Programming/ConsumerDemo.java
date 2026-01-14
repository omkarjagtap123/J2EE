package Functional_Programming;

public class ConsumerDemo {

	public  Consumer m1()
	{
		Consumer<String> c1 = (a)->{ System.out.println(a); };
		return c1;
	}
	
	public void m2(Consumer c)
	{
		c.accept("J2EE");
	}
}
