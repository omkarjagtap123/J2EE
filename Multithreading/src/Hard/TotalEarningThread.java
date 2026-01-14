package Hard;

public class  TotalEarningThread extends Thread{

	TotalEarning te;
	
	TotalEarningThread(TotalEarning te)
	{
		this.te=te;
	}
	
	@Override
	public void run() {
		te.print();
	}
	
}
