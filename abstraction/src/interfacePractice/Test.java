package interfacePractice;

public class Test implements B
{

	@Override
	public void show() {
		System.out.println("show");
		
	}

	@Override
	public void test() {
		System.out.println("test");
		
	}

	@Override
	public void demo() {

		System.out.println("demo ");
	}

	public static void main(String[] args) {
	
		Test obj = new Test();
		obj.show();//show()-Test
		
		B obj1 = new Test();
		obj1.show();//show()-B
		
		
		
		
		
	}
}
