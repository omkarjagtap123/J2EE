package anonymousClass;

public class ADriver {

	public static void main(String[] args) {


		A a = new A() {
			public void test()
			{
				System.out.println("test..");
			}
			public void run()
			{
				System.out.println("run fast");
			}
		};
		
		a.test();
		a.run();
		

	}

}
