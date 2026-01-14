package Hard;

public class TotalEarning {

	int total;
	
	public void print()
	{
		//System.out.println("print..");
		synchronized (this) {
		
		for(int i=1; i<=100000; i++)
		{
			total = total + 100;
		}
		this.notify();
		}
	}
}
