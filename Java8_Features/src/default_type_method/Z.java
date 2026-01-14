package default_type_method;

public class Z implements X,Y 
{
	public void m1()
	{
		System.out.println("m1() of Z");
	}
	
	public void m2()
	{
		System.out.println("m2() of Z");
		Y.super.m2();
	}
}
