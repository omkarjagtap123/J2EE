package Hard;

public class NumberThead1 extends Thread{

	Number n;
	int data;
	
	public NumberThead1(Number n,int data) {
		this.n=n;
		this.data=data;
		
	}
	
	@Override
	public void run() {
		n.print(data);
	}
}
