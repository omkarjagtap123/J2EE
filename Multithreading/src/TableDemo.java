
public class TableDemo {

public static void main(String[] args) {
	
		System.out.println(Thread.currentThread());
		
		TableThread t1  = new TableThread();
		t1.start();
		
		TableThread2 t2  = new TableThread2();
		t2.start(); 
	    
		
	}
}
