
//	 //wap to print tables of 3 and 5 by creating individual threads for both the members.

public class TableThread extends Thread{

	
	public void tableOf3()
	{
		for(int i=1; i<=10; i++)
		{
			System.out.println(" 3 x "+i+ " = "+3*i);
		}
	}
	
	@Override
	public void run() {
		tableOf3();
		
	}
	
	
}
