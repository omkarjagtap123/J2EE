package Hard;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NumberUser {
public static void main(String[] args) {
	
	ExecutorService exe = Executors.newFixedThreadPool(10);
	
	Number n = new Number();
	
	for(int i=1; i<=100; i++) {
	NumberThead1 t1 = new NumberThead1(n, i);
	//t1.start();
	exe.submit(t1);
	}
	exe.shutdown();
}
}
