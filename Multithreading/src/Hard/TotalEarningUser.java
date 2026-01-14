package Hard;

public class TotalEarningUser {

	public static void main(String[] args) throws InterruptedException {
		
		TotalEarning te = new TotalEarning();
		
		TotalEarningThread t   = new TotalEarningThread(te);
		
		
		
		//sleep() stop the execution of thread for some milisecond , it doesnt involve in inter thread communication
		//wait() is used for inter thread communication
		//wait() , notify() used only inside synchronized block 
		//wait() and notify() are involve in inter threaad communication 
		//wait() and notify() available in Object class why because synchronization is object level concept not a method level
//		try {
//			Thread.sleep(3000);
//		} catch (InterruptedException e) {
//			
//			e.printStackTrace();
//		}
		
		t.start();
		
		synchronized (te) {
			te.wait(2000);
		}
		
		System.out.println(te.total);
		
		System.out.println("main ended");
		
		
		
		//Difference between sleep() and wait()
		//Diff between wait() and notify()
		//what is inter thread communication ? how can we achieve inter thread communication ?
		
		//wait() , notify() and notifyAll() is present in Object class but not in thread class why
		
	}
}
