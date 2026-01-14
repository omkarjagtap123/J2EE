package interfacePractice;

public class AnonymouseDriver {

	public static void main(String[] args) {

		B obj = new B() {

			@Override
			public void show() {
				System.out.println("show ");
				
			}

			@Override
			public void test() {
					System.out.println("test..");
			}

			@Override
			public void demo() {
				System.out.println("demo ");
			}
			
		};
		
		System.out.println(obj);
		obj.show();
		obj.demo();
		obj.test();

	}

}
