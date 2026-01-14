package StreamProgram;

import java.util.ArrayList;

public class Program18 {
public static void main(String[] args) {
	//18. Find product of all numbers
	ArrayList<Integer> al = new ArrayList<>();
	al.add(10);
	al.add(20);
	al.add(30);
	
	int res = al.stream().reduce(1, (a,b)->a*b);
	System.out.println(res);
}
}
