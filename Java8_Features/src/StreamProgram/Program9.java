package StreamProgram;

import java.util.ArrayList;

public class Program9 {
public static void main(String[] args) {
	//9. Check if all elements are positive
	
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(-67);
	al.add(101);
	al.add(45);
	al.add(-8);
	al.stream().filter(i->i>=0).forEach(System.out::println);
	System.out.println(al.stream().allMatch(i->i>=0));
}
}
