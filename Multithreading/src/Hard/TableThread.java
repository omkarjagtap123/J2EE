package Hard;

public class TableThread extends Thread{

	Table t;
	int i;
	
	public TableThread(Table t,int i)
	{
		this.t=t;
		this.i=i;
	}
	
	@Override
	public void run() {
		t.print(i);
	}
	
}
