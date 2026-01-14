package StreamProgram;

import java.util.ArrayList;

public class Program19 {
public static void main(String[] args) {
	//19.  Get a list of square of numbers
	ArrayList<Integer> al = new ArrayList<>();
	al.add(10);
	al.add(20);
	al.add(30);
	
	System.out.println(al.stream().map(i->i*i).toList());
}
}
