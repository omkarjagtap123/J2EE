package Stream;

import java.util.ArrayList;
import java.util.function.Consumer;

public class StreamForPredicateUser {
public static void main(String[] args) {
	
	ArrayList<Integer> al = new ArrayList<Integer>();
	al.add(10);
	al.add(20);
	al.add(30);
	al.add(40);
	al.add(9);
	al.add(33);
	
	
	
	System.out.println("Even numbers are :");
	StreamForPredicate.of(al).filter(i->i%2==0).forEach(System.out::println);
	
	System.out.println("Odd numbers are :");
	
	StreamForPredicate.of(al).filter(i->i%2!=0).forEach(System.out::println);;
	
	
}
}
