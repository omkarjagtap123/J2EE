package interfacePractice;

public class AbstractADriver  
{
	public static void main(String[] args) {
		
		AbstractA a1 = new AbstractA() {

			@Override
			public void test() {
				System.out.println("test...");	
			}

			@Override
			public void show() {
				System.out.println("show........");	
			}
		};
		
		a1.test();
		a1.show();
		a1.demo();
	}
}
