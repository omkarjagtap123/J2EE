package MethodReference;
		
import java.util.ArrayList;
import java.util.function.Consumer;
		
		
public class User {
		
	public static void main(String[] args) {
		
		ArrayList al = new ArrayList();
		
		al.add(10);
		al.add(30);
		al.add(40);
		al.add(50);
		
		Consumer c = System.out :: println;
		al.forEach(c);
		
		Consumer c1 = (i) -> { System.out.println(i); };
		al.forEach(c1);
	}

}
