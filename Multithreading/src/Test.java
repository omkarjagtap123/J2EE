

public class Test extends Thread {

	@Override
	public void run() {
		for(int i=0;i<5;i++)
		{
			System.out.println(Thread.currentThread().getName());
		}
	}
	
	public static void main(String[] args) {
		System.out.println(Thread.currentThread());
		System.out.println("main begin");
		Test t1 = new Test();
		t1.start();
		t1.setName("1st thread");
		System.out.println("===============");
		Test t2 = new Test();
		t2.start();
		t2.setName("2nd thread");
		
		System.out.println("main ended");
		
		 
	}
}

