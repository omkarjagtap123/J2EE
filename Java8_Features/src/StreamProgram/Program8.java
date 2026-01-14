package StreamProgram;

import java.util.ArrayList;

public class Program8 {
public static void main(String[] args) {
	
	// 8. Check if any number is divisible by 5.
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(67);
	al.add(101);
	al.add(45);
	al.add(8);
	al.stream().filter(i->i%5==0).forEach(System.out::println);
	boolean b = al.stream().anyMatch(i->i%5==0);
	System.out.println(b);
}
}
