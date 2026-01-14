package anonymousClass;

public class BDriver {
	public static void main(String[] args) {
		
		B b = new B() {

			@Override
			public void run() {
				System.out.println("run fast..");
				
			}
			
			public void m1()
			{
				System.out.println("m1() implementation");
			}
			
		};
		
		b.run();//run fast..
		b.m1();//run fast..
	}

}
