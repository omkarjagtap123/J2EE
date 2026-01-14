package StreamProgram;

import java.util.ArrayList;
import java.util.List;

public class Program50 {
public static void main(String[] args) {
	// 50. Find common elements between two lists
	
	ArrayList<Integer> al = new ArrayList<Integer>();
	al.add(50);
	al.add(33);
	al.add(67);
	al.add(50);
	al.add(33);
	
	ArrayList<Integer> al2 = new ArrayList<Integer>();
	al2.add(50);
	al2.add(30);
	al2.add(67);
	al2.add(55);
	al2.add(33);
	
	  List<Integer> common = al.stream().filter(al2::contains).distinct().toList();
	  System.out.println(common);
	
}
}
