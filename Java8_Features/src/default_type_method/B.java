package default_type_method;

public class B implements A
{

	@Override
	public void demo() {
		System.out.println("demo() B");
	}
	@Override
	public void test() {
		
		System.out.println("test() B");
		
	}

	@Override
	public void run() {
		
		System.out.println("run() B");
		
	}

	//override default method
	public void m1()
	{
		A.super.m1();
	}
}
