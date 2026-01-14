package StreamProgram;

import java.util.ArrayList;

public class Program17 {
	public static void main(String[] args) {
		
	
	// 17. Find average of numbers in a list.
	ArrayList<Integer> al = new ArrayList<>();
	al.add(10);
	al.add(20);
	al.add(30);
	
	
	System.out.println(al.stream().mapToInt(i->i).average());
	
	
}
}