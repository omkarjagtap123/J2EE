
public class TableThread2 extends Thread{

	@Override
	public void run() {
		for(int i=1; i<=10; i++)
		{
			System.out.println(" 5 x "+i+ " =  "+ 5*i);
		}
	}
}
