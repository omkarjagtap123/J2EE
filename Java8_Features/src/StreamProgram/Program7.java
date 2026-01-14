package StreamProgram;

import java.util.ArrayList;

public class Program7 {
public static void main(String[] args) {
	//7.Count elements greater than a given number (10)
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(67);
	al.add(101);
	al.add(45);
	al.add(8);
	long cnt = al.stream().filter(i->i>10).count();
	System.out.println(cnt);//4
	
}
}
