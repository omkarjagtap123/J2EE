package StreamProgram;

import java.util.ArrayList;

public class Program23 {
public static void main(String[] args) {
	// 23. Find duplicate elements in a list
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(-67);
	al.add(101);
	al.add(45);
	al.add(10);
	al.add(45);
	
	System.out.println(al.stream().distinct().toList());
	
}
}
