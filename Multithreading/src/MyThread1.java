
public class MyThread1 implements Runnable {

	@Override
	public void run() {
		for(int i=1; i<=10; i++)
		{
			System.out.println(" 5 x "+i+ " =  "+ 5*i);
		}
	}
	
	public static void main(String[] args) {
		
		MyThread1 t1 = new MyThread1();
		Thread t2 = new Thread(t1);
		t2.start();
		
		Runnable r1 = ()->{
			for(int i=1; i<=10; i++)
			{
				System.out.println(" 3 x "+i+ " = "+3*i);
			}
		};
		
		Thread t3 = new Thread(r1);
		t3.start();
		}
	}

	

