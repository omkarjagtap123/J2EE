package StreamProgram;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Program33 {
public static void main(String[] args) {
	// 33. Find the number of characters in each string
	ArrayList<String> al = new ArrayList<String>();
	al.add("omkar");
	al.add("ram");
	al.add("allen");
	al.add("sam");
	al.add("virat");
	al.add("dhoni");
	
	System.out.println(al.stream().map(i->i.length()).collect(Collectors.toList()));
}
}
