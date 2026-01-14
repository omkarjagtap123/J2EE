
public class TestThread extends Thread {

	public void print()
	{
		for(int i=0;i<5;i++)
		{
			System.out.println("hello"+i);
		}
		
	}
	
	@Override
	public void run() {
		print();
	}
	
	public static void main(String[] args) {
		System.out.println("main begin");
		TestThread t1 = new TestThread();
		t1.start();
		System.out.println("===============");
		TestThread t2 = new TestThread();
		t2.start();
		System.out.println("main ended");
		
		 
	}
}
