package StreamProgram;

import java.util.ArrayList;

public class Program16 {
public static void main(String[] args) {
	// 16. Find sum of all numbers in a list.
	ArrayList<Integer> al = new ArrayList<>();
	al.add(10);
	al.add(20);
	al.add(30);

	int res = al.stream().reduce(0, (a,b)->a+b);
	System.out.println(res);//60
	
}
}
